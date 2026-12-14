package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.model.Booking;
import com.ticketbooking.ticket_booking_backend.model.BookingStatus;
import com.ticketbooking.ticket_booking_backend.model.SeatStatus;
import com.ticketbooking.ticket_booking_backend.model.ShowSeat;
import com.ticketbooking.ticket_booking_backend.repository.BookingRepository;
import com.ticketbooking.ticket_booking_backend.repository.ShowSeatRepository;
import jakarta.transaction.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class BookingExpirationScheduler {
    private final BookingRepository bookingRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingExpirationScheduler(BookingRepository bookingRepository, ShowSeatRepository showSeatRepository){
        this.bookingRepository=bookingRepository;
        this.showSeatRepository=showSeatRepository;
    }
    @Scheduled(fixedRate = 30000)
    @Transactional
    public void releaseExpiredBookings(){
        LocalDateTime cutoffTime=LocalDateTime.now().minusMinutes(2);
        List<Booking> expiredBooking= bookingRepository.findAllByStatusAndBookingTimeBefore(BookingStatus.PENDING, cutoffTime);

        System.out.println("[Scheduler] Cutoff: " + cutoffTime + " | Found: " + expiredBooking.size());

        for(Booking booking : expiredBooking){
            List<Long> seatIds=booking.getBookedSeats().stream().map(ShowSeat::getId).toList();

            System.out.println("[Scheduler] Expiring booking " + booking.getId() + " with seats: " + seatIds);

            List<ShowSeat> lockedSeats=showSeatRepository.findAllByShowIdAndIdInWithLock(booking.getShow().getId(), seatIds);

            for(ShowSeat seat: lockedSeats){
                if(seat.getStatus()== SeatStatus.LOCKED){
                    seat.setStatus(SeatStatus.AVAILABLE);
                    seat.setLockedAt(null);
                    seat.setBooking(null);
                }
            }
            showSeatRepository.saveAll(lockedSeats);
            booking.setStatus(BookingStatus.EXPIRED);
            bookingRepository.save(booking);
        }

    }

}
