package com.ticketbooking.ticket_booking_backend.dto;

import com.ticketbooking.ticket_booking_backend.model.BookingStatus;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

public class BookingResponse {

    private Long id;
    private Long userId;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private LocalDateTime showTime;
    private List<String> seatNumbers;
    private double totalPrice;
    private BookingStatus status;
    private LocalDateTime bookingTime;

    protected BookingResponse(){}
    public BookingResponse(Long id, Long userId, String movieTitle, String theatreName, String screenName, LocalDateTime showTime, List<String> seatNumbers, double totalPrice, BookingStatus status, LocalDateTime bookingTime){
        this.id=id;
        this.userId=userId;
        this.movieTitle=movieTitle;
        this.theatreName=theatreName;
        this.screenName=screenName;
        this.showTime=showTime;
        this.seatNumbers=seatNumbers;
        this.totalPrice=totalPrice;
        this.status=status;
        this.bookingTime=bookingTime;
    }
    public Long getId(){
        return id;
    }
    public Long getUserId(){
        return userId;
    }
    public String getMovieTitle(){
        return movieTitle;
    }
    public String getTheatreName(){
        return theatreName;
    }
    public String getScreenName(){
        return screenName;
    }
    public LocalDateTime getShowTime(){
        return  showTime;
    }
    public List<String> getSeatNumbers(){
        return seatNumbers;
    }
    public double getTotalPrice(){
        return totalPrice;
    }
    public BookingStatus getStatus(){
        return status;
    }
    public LocalDateTime getBookingTime(){
        return bookingTime;
    }

}
