package com.ticketbooking.ticket_booking_backend.model;


import jakarta.persistence.*;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Table(name ="seats")
public class Seat {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String seatNumber;

    @Column(nullable = false)
    private String seatType;

    @ManyToOne
    @JoinColumn(name = "screen_id", nullable = false)
    private Screen screen;

    protected Seat(){

    }
    public Seat(String seatNumber, String seatType, Screen screen){
        this.seatNumber=seatNumber;
        this.seatType=seatType;
        this.screen=screen;
    }
    public Long getId(){
        return id;
    }
    public String getSeatNumber(){
        return  seatNumber;
    }
    public String getSeatType(){
        return seatType;
    }
    public Screen getScreen(){
        return screen;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setSeatNumber(String seatNumber){
        this.seatNumber=seatNumber;
    }
    public void setSeatType(String seatType){
        this.seatType=seatType;
    }
    public void setScreen(Screen screen){
        this.screen=screen;
    }

}
