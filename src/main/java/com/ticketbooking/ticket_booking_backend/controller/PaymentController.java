package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.dto.PaymentRequest;
import com.ticketbooking.ticket_booking_backend.dto.PaymentResponse;
import com.ticketbooking.ticket_booking_backend.model.User;
import com.ticketbooking.ticket_booking_backend.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    @PostMapping("/pay")
    public ResponseEntity<PaymentResponse> processingPayment(@Valid @RequestBody PaymentRequest request, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.processPayment(request, currentUser));
    }
    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<PaymentResponse> getPaymentByTransactionId(@PathVariable String transactionId, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.ok(paymentService.getPaymentByTransactionId(transactionId, currentUser));
    }
    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByBookingId(@PathVariable Long bookingId, @AuthenticationPrincipal User currentUser){
        return ResponseEntity.ok(paymentService.getPaymentsByBookingId(bookingId, currentUser));
    }
    @GetMapping("/my")
    public ResponseEntity<Page<PaymentResponse>> getMyPayments(@AuthenticationPrincipal User currentUser, @PageableDefault(size = 10, sort = "paymentTime", direction = Sort.Direction.DESC)Pageable pageable){
        return ResponseEntity.ok(paymentService.getMyPayments(currentUser.getId(), pageable));
    }
}
