package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.dto.BookingRequest;
import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.Booking;
import com.ticketbooking.ticket_booking_backend.repository.BookingRepository;
import com.ticketbooking.ticket_booking_backend.repository.ShowRepository;
import com.ticketbooking.ticket_booking_backend.repository.ShowSeatRepository;
import com.ticketbooking.ticket_booking_backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository, ShowRepository showRepository, ShowSeatRepository showSeatRepository){
        this.bookingRepository=bookingRepository;
        this.userRepository=userRepository;
        this.showRepository=showRepository;
        this.showSeatRepository=showSeatRepository;
    }
}
