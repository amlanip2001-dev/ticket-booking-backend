package com.ticketbooking.ticket_booking_backend.repository;

import com.ticketbooking.ticket_booking_backend.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {
    List<Screen> findByTheatreId(Long theatreId);
}
