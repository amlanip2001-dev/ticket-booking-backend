package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.dto.BookingResponse;
import com.ticketbooking.ticket_booking_backend.dto.PaymentRequest;
import com.ticketbooking.ticket_booking_backend.dto.PaymentResponse;
import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.*;
import com.ticketbooking.ticket_booking_backend.repository.BookingRepository;
import com.ticketbooking.ticket_booking_backend.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final BookingService bookingService;

    public PaymentService(PaymentRepository paymentRepository, BookingRepository bookingRepository, BookingService bookingService){
        this.paymentRepository=paymentRepository;
        this.bookingRepository=bookingRepository;
        this.bookingService=bookingService;
    }
    private PaymentResponse mapToPaymentResponse(Payment payment, BookingStatus bookingStatus){
        return new PaymentResponse(
                payment.getId(),
                payment.getTransactionId(),
                payment.getBooking().getId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                bookingStatus,
                payment.getFailureReason(),
                payment.getPaymentTime()
        );
    }
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request, User currentUser){
        Booking booking=bookingRepository.findById(request.getBookingId()).orElseThrow(() -> new ResourceNotFoundException("No such booking exist with bookingId:"+request.getBookingId()));
        if(!booking.getUser().getId().equals(currentUser.getId()))
            throw new AccessDeniedException("Access denied(user id mismatch)");
        if(paymentRepository.existsByBookingIdAndPaymentStatus(booking.getId(), PaymentStatus.SUCCESS))
            throw new IllegalStateException("Payment is already completed for this booking");
        if(!(booking.getStatus()== BookingStatus.PENDING))
            throw new IllegalStateException("Can't process the payment with booking status:"+booking.getStatus());
        String transactionId= "TXN-" + UUID.randomUUID().toString().substring(0,12).toUpperCase();
        boolean isSuccess= request.isSimulateSuccess() == null || request.isSimulateSuccess();
        if(!isSuccess){
            Payment failedPayment=new Payment(transactionId, booking,currentUser, booking.getTotalAmount(), request.getPaymentMethod(), PaymentStatus.FAILED, "Simulated payment gateway decline");
            Payment savedPayment=paymentRepository.save(failedPayment);
            return mapToPaymentResponse(savedPayment, booking.getStatus());
        }
        BookingResponse confirmed=bookingService.confirmBooking(booking.getId(), currentUser.getId());
        Payment payment=new Payment(transactionId, booking, currentUser, booking.getTotalAmount(), request.getPaymentMethod(), PaymentStatus.SUCCESS, null);
        Payment savedPayment=paymentRepository.save(payment);
        return mapToPaymentResponse(savedPayment, confirmed.getStatus());
    }
    public PaymentResponse getPaymentByTransactionId(String transactionId, User currentUser){
        Payment payment=paymentRepository.findByTransactionId(transactionId).orElseThrow(() -> new ResourceNotFoundException("No such Payment exist with transaction Id"+transactionId));
        if(!payment.getUser().getId().equals(currentUser.getId()) && !(currentUser.getRole() == Role.ROLE_ADMIN))
            throw new AccessDeniedException("You are not authorize to perform this task");
        return mapToPaymentResponse(payment, payment.getBooking().getStatus());
    }
    public List<PaymentResponse> getPaymentsByBookingId(Long bookingId, User currentUser){
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("No such booking exist for id:" +bookingId));
        if(!(booking.getUser().getId().equals(currentUser.getId())) && !(currentUser.getRole() == Role.ROLE_ADMIN))
            throw new AccessDeniedException("Access denied during user authentication");
        return paymentRepository.findByBookingId(bookingId).stream().map(payment -> mapToPaymentResponse(payment, booking.getStatus())).toList();
    }
    public Page<PaymentResponse> getMyPayments(Long userId, Pageable pageable){
        return paymentRepository.findByUserId(userId, pageable).map(payment -> mapToPaymentResponse(payment, payment.getBooking().getStatus()));
    }
}
