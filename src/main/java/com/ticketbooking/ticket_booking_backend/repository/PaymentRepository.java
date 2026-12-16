package com.ticketbooking.ticket_booking_backend.repository;

import com.ticketbooking.ticket_booking_backend.model.Payment;
import com.ticketbooking.ticket_booking_backend.model.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByTransactionId(String transactionId);
    List<Payment> findByBookingId(Long bookingId);
    Page<Payment> findByUserId(Long userId, Pageable pageable);
    boolean existsByBookingIdAndPaymentStatus(Long bookingId, PaymentStatus paymentStatus);
    Optional<Payment> findByBookingIdAndPaymentStatus(Long bookingId, PaymentStatus paymentStatus);
}
