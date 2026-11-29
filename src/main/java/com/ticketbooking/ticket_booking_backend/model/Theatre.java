package com.ticketbooking.ticket_booking_backend.model;


import jakarta.persistence.*;

@Entity
@Table(name= "theatres")
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    private String address;

    protected Theatre(){

    }
    public Theatre(String name, String city, String address){
        this.name=name;
        this.city=city;
        this.address=address;
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public String getCity(){
        return city;
    }
    public String getAddress(){
        return address;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setCity(String city){
        this.city=city;
    }
    public void setAddress(String address){
        this.address=address;
    }
}
