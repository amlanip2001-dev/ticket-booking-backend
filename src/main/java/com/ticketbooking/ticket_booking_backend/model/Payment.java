package com.ticketbooking.ticket_booking_backend.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String transactionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    private String failureReason;

    @Column(nullable = false)
    private LocalDateTime paymentTime;

    protected Payment(){}
    public Payment(String transactionId, Booking booking, User user, double amount, PaymentMethod paymentMethod, PaymentStatus paymentStatus, String failureReason){
        this.transactionId=transactionId;
        this.booking=booking;
        this.user=user;
        this.amount=amount;
        this.paymentMethod=paymentMethod;
        this.paymentStatus=paymentStatus;
        this.failureReason=failureReason;
        this.paymentTime=LocalDateTime.now();
    }
    public Long getId(){
        return id;
    }
    public String getTransactionId(){
        return transactionId;
    }
    public Booking getBooking(){
        return booking;
    }
    public User getUser(){
        return user;
    }
    public double getAmount(){
        return amount;
    }
    public PaymentMethod getPaymentMethod(){
        return paymentMethod;
    }
    public PaymentStatus getPaymentStatus(){
        return paymentStatus;
    }
    public String getFailureReason(){
        return failureReason;
    }
    public LocalDateTime getPaymentTime(){
        return paymentTime;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setTransactionId(String transactionId){
        this.transactionId=transactionId;
    }
    public void setBooking(Booking booking){
        this.booking=booking;
    }
    public void setUser(User user){
        this.user=user;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }
    public void setPaymentMethod(PaymentMethod paymentMethod){
        this.paymentMethod=paymentMethod;
    }
    public void setPaymentStatus(PaymentStatus paymentStatus){
        this.paymentStatus=paymentStatus;
    }
    public void setFailureReason(String failureReason){
        this.failureReason=failureReason;
    }
    public void setPaymentTime(LocalDateTime paymentTime){
        this.paymentTime=paymentTime;
    }
}
