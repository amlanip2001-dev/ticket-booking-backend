package com.ticketbooking.ticket_booking_backend.dto;

import com.ticketbooking.ticket_booking_backend.model.BookingStatus;
import com.ticketbooking.ticket_booking_backend.model.PaymentMethod;
import com.ticketbooking.ticket_booking_backend.model.PaymentStatus;

import java.time.LocalDateTime;

public class PaymentResponse {

    private Long paymentId;
    private String transactionId;
    private  Long bookingId;
    private double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private BookingStatus bookingStatus;
    private String failureReason;
    private LocalDateTime paymentTime;

    public PaymentResponse(Long paymentId, String transactionId,
                           Long bookingId, double amount, PaymentMethod paymentMethod,
                           PaymentStatus paymentStatus, BookingStatus bookingStatus,
                           String failureReason, LocalDateTime paymentTime){
        this.paymentId=paymentId;
        this.transactionId=transactionId;
        this.bookingId=bookingId;
        this.amount=amount;
        this.paymentMethod=paymentMethod;
        this.paymentStatus=paymentStatus;
        this.bookingStatus=bookingStatus;
        this.failureReason=failureReason;
        this.paymentTime=paymentTime;

    }
    public Long getPaymentId() {
        return paymentId;
    }
    public String getTransactionId() {
        return transactionId;
    }
    public Long getBookingId() {
        return bookingId;
    }
    public double getAmount() {
        return amount;
    }
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }
    public String getFailureReason() {
        return failureReason;
    }
    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }
}
