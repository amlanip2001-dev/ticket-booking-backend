package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.dto.BookingRequest;
import com.ticketbooking.ticket_booking_backend.dto.BookingResponse;
import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.exception.SeatUnavailableException;
import com.ticketbooking.ticket_booking_backend.model.*;
import com.ticketbooking.ticket_booking_backend.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import org.springframework.security.access.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public BookingService(UserRepository userRepository, ShowRepository showRepository, ShowSeatRepository showSeatRepository, BookingRepository bookingRepository, PaymentRepository paymentRepository){
        this.userRepository=userRepository;
        this.showRepository=showRepository;
        this.showSeatRepository=showSeatRepository;
        this.bookingRepository=bookingRepository;
        this.paymentRepository=paymentRepository;
    }
    private BookingResponse mapToBookingResponse(Booking booking){
         List<String> seatNumbers=booking.getBookedSeats().stream().map(showSeat -> showSeat.getSeat().getSeatNumber()).toList();

         return new BookingResponse(booking.getId(),
                 booking.getUser().getId(),
                 booking.getShow().getMovie().getTitle(),
                 booking.getShow().getScreen().getTheatre().getName(),
                 booking.getShow().getScreen().getName(),
                 booking.getShow().getShowTime(),
                 seatNumbers,
                 booking.getTotalAmount(),
                 booking.getStatus(),
                 booking.getBookingTime());
    }
    @Transactional
    public BookingResponse createBooking(BookingRequest request, Long userId){

        if(request.getShowSeatIds()==null || request.getShowSeatIds().isEmpty())
            throw new ResourceNotFoundException("Invalid booking request");

        User user=userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("Invalid user details"));
        Show show=showRepository.findById(request.getShowId()).orElseThrow(() -> new ResourceNotFoundException("Invalid show details"));

        List<ShowSeat> requestedSeats=showSeatRepository.findAllByShowIdAndIdInWithLock(request.getShowId(), request.getShowSeatIds());

        if(requestedSeats.size() != request.getShowSeatIds().size())
            throw new ResourceNotFoundException("one or more selected sit doesn't exist for this show");

        double totalAmount=0.0;
        for(ShowSeat seat: requestedSeats){
            if(seat.getStatus() != SeatStatus.AVAILABLE)
                throw new SeatUnavailableException("One or more seats been already taken by somebody");
            totalAmount += seat.getPrice();
            seat.setStatus(SeatStatus.LOCKED);
            seat.setLockedAt(LocalDateTime.now());
        }
        Booking booking = new Booking(user, show, requestedSeats, totalAmount, BookingStatus.PENDING);
        Booking savedBooking=bookingRepository.save(booking);

        for(ShowSeat seat: requestedSeats){
            seat.setBooking(savedBooking);
        }
        showSeatRepository.saveAll(requestedSeats);

        return mapToBookingResponse(savedBooking);
    }
    @Transactional
    public BookingResponse confirmBooking(Long bookingId, Long userId){
        Booking booking= bookingRepository.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: "+bookingId));
        if(!booking.getUser().getId().equals(userId))
            throw new AccessDeniedException("Access denied for id:"+userId);
        if(booking.getStatus() != BookingStatus.PENDING)
            throw new IllegalStateException("Booking is not is pending state");
        List<Long> seatIds= booking.getBookedSeats().stream()
                .map(ShowSeat::getId)
                .toList();
        List<ShowSeat> lockedSeats= showSeatRepository.findAllByShowIdAndIdInWithLock(booking.getShow().getId(), seatIds);

        for(ShowSeat seat: lockedSeats){
            if(seat.getStatus() != SeatStatus.LOCKED)
                throw new SeatUnavailableException("Seat : "+seat.getId()+" is no longer locked. ");
            seat.setStatus(SeatStatus.BOOKED);
            seat.setLockedAt(null);
        }
        showSeatRepository.saveAll(lockedSeats);
        booking.setStatus(BookingStatus.CONFIRMED);

        return mapToBookingResponse(bookingRepository.save(booking));
    }
    @Transactional
    public BookingResponse cancelBooking(Long bookingId, Long userId){
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("No such booking exist"));
        if(!booking.getUser().getId().equals(userId))
            throw new AccessDeniedException("You are not authorize to make this change");
        if(booking.getStatus() == BookingStatus.CANCELLED){
            throw new IllegalStateException("Booking is already cancelled");
        }
        List<Long> cancelledSeatIds= booking.getBookedSeats().stream().map(ShowSeat::getId).toList();

        List<ShowSeat> lockedSeats=showSeatRepository.findAllByShowIdAndIdInWithLock(booking.getShow().getId(), cancelledSeatIds);

        for(ShowSeat seat: lockedSeats){
            seat.setStatus(SeatStatus.AVAILABLE);
            seat.setLockedAt(null);
            seat.setBooking(null);
        }
        showSeatRepository.saveAll(lockedSeats);
        if(booking.getStatus() == BookingStatus.CONFIRMED){
            paymentRepository.findByBookingIdAndPaymentStatus(booking.getId(), PaymentStatus.SUCCESS)
                    .ifPresent(payment -> payment.setPaymentStatus(PaymentStatus.REFUNDED));
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return mapToBookingResponse(bookingRepository.save(booking));
    }
    public BookingResponse getBookingById(Long id, User currentUser){
        Booking booking =bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No such booking exist with id:"+id));
        boolean isOwner=booking.getUser().getId().equals(currentUser.getId());
        boolean isAdmin=(currentUser.getRole()==Role.ROLE_ADMIN);
        if(!isOwner && !isAdmin)
            throw new AccessDeniedException("You are not authorised to view this booking");
        return mapToBookingResponse(booking);
    }
    public Page<BookingResponse> getBookingsByUser(Long userId, Pageable pageable){
        return bookingRepository.findByUserId(userId, pageable).map(this::mapToBookingResponse);

    }
}
