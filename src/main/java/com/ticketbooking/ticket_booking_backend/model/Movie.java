package com.ticketbooking.ticket_booking_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name="movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String genre;
    private int durationMinutes;
    private String language;

    protected Movie(){

    }
    public Movie(String title, String genre, int durationMinutes, String language) {
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.language = language;

    }
    public Long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getGenre(){
        return genre;
    }
    public int getDurationMinutes(){
        return durationMinutes;
    }
    public String getLanguage(){
        return language;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setGenre(String genre){
        this.genre=genre;
    }
    public void setDurationMinutes(int durationMinutes){
        this.durationMinutes=durationMinutes;
    }
    public void setLanguage(String language){
        this.language=language;
    }

}
