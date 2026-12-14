package com.ticketbooking.ticket_booking_backend.dto;

import java.time.LocalDateTime;

public class ShowResponse {

    private Long showId;
    private String movieTitle;
    private String genre;
    private String language;
    private int durationInMinutes;
    private String theatreName;
    private String city;
    private String screenName;
    private LocalDateTime showTime;
    private double ticketPrice;

    protected ShowResponse(){}
    public ShowResponse(Long showId, String movieTitle, String genre, String language, int durationInMinutes, String theatreName, String city, String screenName, LocalDateTime showTime, double ticketPrice){
        this.showId=showId;
        this.movieTitle=movieTitle;
        this.genre=genre;
        this.language=language;
        this.durationInMinutes=durationInMinutes;
        this.theatreName=theatreName;
        this.city=city;
        this.screenName=screenName;
        this.showTime=showTime;
        this.ticketPrice=ticketPrice;
    }
    public Long getShowId(){
        return showId;
    }
    public String getMovieTitle(){
        return movieTitle;
    }
    public String getGenre(){
        return genre;
    }
    public String getLanguage(){
        return language;
    }
    public int getDurationInMinutes(){
        return durationInMinutes;
    }
    public String getTheatreName(){
        return theatreName;
    }
    public String getCity(){
        return  city;
    }
    public String getScreenName(){
        return screenName;
    }
    public LocalDateTime getShowTime(){
        return showTime;
    }
    public double getTicketPrice(){
        return ticketPrice;
    }
}
