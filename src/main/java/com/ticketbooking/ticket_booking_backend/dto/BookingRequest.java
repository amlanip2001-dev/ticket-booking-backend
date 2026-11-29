package com.ticketbooking.ticket_booking_backend.dto;

import java.util.List;

public class BookingRequest {

    private Long userId;
    private Long showId;
    private List<Long> showSeatIds;

    public BookingRequest(){}

    public Long getUserId(){
        return userId;
    }
    public Long getShowId(){
        return showId;
    }
    public List<Long> getShowSeatIds(){
        return showSeatIds;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public void setShowSeatIds(List<Long> showSeatIds) {
        this.showSeatIds = showSeatIds;
    }
}
