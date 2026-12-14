package com.ticketbooking.ticket_booking_backend.dto;

import com.ticketbooking.ticket_booking_backend.model.SeatStatus;

public class ShowSeatResponse {

    private Long id;
    private String seatNumber;
    private String seatType;
    private double price;
    private SeatStatus status;

    protected ShowSeatResponse(){}
    public ShowSeatResponse(Long id, String seatNumber, String seatType, double price, SeatStatus status){
        this.id=id;
        this.seatNumber=seatNumber;
        this.seatType=seatType;
        this.price=price;
        this.status=status;
    }
    public Long getId(){
        return id;
    }
    public String getSeatNumber(){
        return seatNumber;
    }
    public String getSeatType(){
        return seatType;
    }
    public double getPrice(){
        return price;
    }
    public SeatStatus getStatus(){
        return status;
    }
}
