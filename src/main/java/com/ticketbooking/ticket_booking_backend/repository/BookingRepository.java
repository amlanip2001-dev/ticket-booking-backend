package com.ticketbooking.ticket_booking_backend.repository;

import com.ticketbooking.ticket_booking_backend.model.Booking;
import com.ticketbooking.ticket_booking_backend.model.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    Page<Booking> findByUserId(Long userId, Pageable pageable);
    List<Booking> findAllByStatusAndBookingTimeBefore(BookingStatus status, LocalDateTime cutoffTime);
}
