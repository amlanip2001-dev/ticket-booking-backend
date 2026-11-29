package com.ticketbooking.ticket_booking_backend.service;

import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.Screen;
import com.ticketbooking.ticket_booking_backend.model.Theatre;
import com.ticketbooking.ticket_booking_backend.repository.ScreenRepository;
import com.ticketbooking.ticket_booking_backend.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenService {
    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;

    public ScreenService(ScreenRepository screenRepository, TheatreRepository theatreRepository){
        this.screenRepository=screenRepository;
        this.theatreRepository=theatreRepository;
    }
    public Screen addScreenToTheatre(Long theatreId, Screen screen){
        Theatre theatre=theatreRepository.findById(theatreId).orElseThrow(() -> new ResourceNotFoundException("Theatre not found with id: "+theatreId));
        screen.setTheatre(theatre);
        return screenRepository.save(screen);
    }
    public List<Screen> getScreenByTheatre(Long theatreId){
        return screenRepository.findByTheatreId(theatreId);
    }
}
