package com.ticketbooking.ticket_booking_backend.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class BookingRequest {

    @NotNull(message = "Show Id can't be empty")
    private Long showId;

    @NotEmpty(message = "At least one seat must be selected")
    @Size(max = 10, message = "Can't book more than 10 seat at once")
    private List<Long> showSeatIds;

    public BookingRequest(){}

    public Long getShowId(){
        return showId;
    }
    public List<Long> getShowSeatIds(){
        return showSeatIds;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public void setShowSeatIds(List<Long> showSeatIds) {
        this.showSeatIds = showSeatIds;
    }
}
