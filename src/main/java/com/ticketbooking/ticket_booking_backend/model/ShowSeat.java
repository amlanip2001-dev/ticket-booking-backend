package com.ticketbooking.ticket_booking_backend.model;


import jakarta.persistence.*;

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
    public SeatStatus getSeatStatus(){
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

}
