package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.Screen;
import com.ticketbooking.ticket_booking_backend.model.Seat;
import com.ticketbooking.ticket_booking_backend.repository.ScreenRepository;
import com.ticketbooking.ticket_booking_backend.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {

    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;

    public SeatService(ScreenRepository screenRepository, SeatRepository seatRepository){
        this.screenRepository=screenRepository;
        this.seatRepository=seatRepository;
    }
    public List<Seat> generateSeatForScreen(Long screenId, int rows, int seatsPerRows, String seatType){
        Screen screen=screenRepository.findById(screenId).orElseThrow(() -> new ResourceNotFoundException("Screen not found with id: "+screenId));

        List<Seat> createdSeats=new ArrayList<>();
        for(int i=0; i<rows; i++){
            char c=(char)('A'+i);
            for(int j=1; j<=seatsPerRows; j++){
                String seatNumber =c+String.valueOf((j));
                Seat seat=new Seat(seatNumber,seatType,screen);
                createdSeats.add(seat);
            }
        }
        return seatRepository.saveAll(createdSeats);
    }
    public List<Seat> getSeatsByScreen(Long screenId){
        return seatRepository.findByScreenId(screenId);
    }

}
