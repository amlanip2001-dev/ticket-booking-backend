package com.ticketbooking.ticket_booking_backend.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="shows")
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime showTime;

    @Column(nullable = false)
    private double ticketPrice;

    @ManyToOne
    @JoinColumn(name="movie_id", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name= "screen_id", nullable = false)
    private Screen screen;

    protected Show(){}
    public Show(LocalDateTime showTime, double ticketPrice, Movie movie, Screen screen){
        this.showTime=showTime;
        this.ticketPrice=ticketPrice;
        this.movie=movie;
        this.screen=screen;
    }
    public Long getId(){
        return id;
    }
    public LocalDateTime getShowTime(){
        return showTime;
    }
    public double getTicketPrice(){
        return ticketPrice;
    }
    public Movie getMovie(){
        return  movie;
    }
    public Screen getScreen(){
        return screen;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setShowTime(LocalDateTime showTime){
        this.showTime=showTime;
    }
    public void setTicketPrice(double ticketPrice){
        this.ticketPrice=ticketPrice;
    }
    public void setMovie(Movie movie){
        this.movie=movie;
    }
    public void setScreen(Screen screen){
        this.screen=screen;
    }

}
