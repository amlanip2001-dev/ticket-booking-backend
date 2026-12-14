package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.dto.BookingRequest;
import com.ticketbooking.ticket_booking_backend.dto.BookingResponse;
import com.ticketbooking.ticket_booking_backend.model.User;
import com.ticketbooking.ticket_booking_backend.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService=bookingService;
    }
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest request, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.createBooking(request, currentUser.getId()));
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(@PathVariable Long id, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.ok(bookingService.getBookingById(id, currentUser));
    }
    @GetMapping("/my")
    public ResponseEntity<Page<BookingResponse>> getMyBookings(@AuthenticationPrincipal User currentUser, @PageableDefault(size = 5) Pageable pageable){
        return ResponseEntity.ok(bookingService.getBookingsByUser(currentUser.getId(), pageable));
    }
    @PatchMapping("/{bookingId}/confirm")
    public ResponseEntity<BookingResponse> confirmBooking(@PathVariable Long bookingId, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.ok(bookingService.confirmBooking(bookingId, currentUser.getId()));
    }
    @PatchMapping("/{bookingId}/cancel")
    public ResponseEntity<BookingResponse> cancelBooking(@PathVariable Long bookingId, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.ok(bookingService.cancelBooking(bookingId, currentUser.getId()));
    }
}
