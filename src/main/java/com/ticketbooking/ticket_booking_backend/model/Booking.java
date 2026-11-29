package com.ticketbooking.ticket_booking_backend.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name= "show_id", nullable = false)
    private Show show;

    @OneToMany
    @JoinColumn(name = "booking_id", nullable = false)
    private List<ShowSeat> bookedSeats;

    @Column(nullable = false)
    private double totalAmount;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @Column(nullable = false)
    private LocalDateTime bookingTime;

    protected Booking(){}
    public Booking(User user, Show show, List<ShowSeat> bookedSeats, double totalAmount, BookingStatus status, LocalDateTime bookingTime){
        this.user=user;
        this.show=show;
        this.bookedSeats=bookedSeats;
        this.status=status;
        this.bookingTime=bookingTime;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Show getShow() {
        return show;
    }
    public void setShow(Show show) {
        this.show = show;
    }
    public List<ShowSeat> getBookedSeats() {
        return bookedSeats;
    }
    public void setBookedSeats(List<ShowSeat> bookedSeats) {
        this.bookedSeats = bookedSeats;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    public BookingStatus getStatus() {
        return status;
    }
    public void setStatus(BookingStatus status) {
        this.status = status;
    }
    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }
}
