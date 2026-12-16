package com.ticketbooking.ticket_booking_backend.dto;

import com.ticketbooking.ticket_booking_backend.model.PaymentMethod;
import jakarta.validation.constraints.NotNull;

public class PaymentRequest {

    @NotNull(message = "booking ID is required")
    private Long bookingId;

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    private Boolean simulateSuccess;

    public PaymentRequest(){}

    public Long getBookingId(){
        return bookingId;
    }
    public PaymentMethod getPaymentMethod(){
        return paymentMethod;
    }
    public Boolean isSimulateSuccess(){
        return simulateSuccess;
    }
    public void setBookingId(Long bookingId){
        this.bookingId=bookingId;
    }
    public void setPaymentMethod(PaymentMethod paymentMethod){
        this.paymentMethod=paymentMethod;
    }
    public void setSimulateSuccess(Boolean simulateSuccess){
        this.simulateSuccess=simulateSuccess;
    }
}
