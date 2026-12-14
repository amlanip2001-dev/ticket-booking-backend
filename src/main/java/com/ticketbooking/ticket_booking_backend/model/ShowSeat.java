package com.ticketbooking.ticket_booking_backend.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name= "show_seats")
public class ShowSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatStatus status;

    @Column(nullable = false)
    private double price;

    @ManyToOne
    @JoinColumn(name= "show_id", nullable = false)
    private Show show;

    @ManyToOne
    @JoinColumn(name= "seat_id", nullable = false)
    private Seat seat;

    @ManyToOne
    @JoinColumn(name ="booking_id")
    @JsonIgnore
    private Booking booking;

    @Column(name = "locked_at")
    private LocalDateTime lockedAt;

    protected ShowSeat(){}
    public ShowSeat(Show show, Seat seat, SeatStatus status, double price){
        this.show=show;
        this.seat=seat;
        this.status=status;
        this.price=price;
    }
    public Long getId(){
        return id;
    }
    public SeatStatus getStatus(){
        return status;
    }
    public Seat getSeat(){
        return seat;
    }
    public Show getShow(){
        return show;
    }
    public double getPrice(){
        return price;
    }
    public Booking getBooking(){
        return booking;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setShow(Show show){
        this.show=show;
    }
    public void setSeat(Seat seat){
        this.seat=seat;
    }
    public void setStatus(SeatStatus status){
        this.status=status;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setBooking(Booking booking){
        this.booking=booking;
    }
    public void setLockedAt(LocalDateTime lockedAt){
        this.lockedAt=lockedAt;
    }
    public LocalDateTime getLockedAt(){
        return lockedAt;
    }

}
