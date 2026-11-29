package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.Theatre;
import com.ticketbooking.ticket_booking_backend.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {
    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository){
        this.theatreRepository=theatreRepository;
    }

    public Theatre addTheatre(Theatre theatre){
        return theatreRepository.save(theatre);
    }
    public List<Theatre> getAllTheatres(){
        return theatreRepository.findAll();
    }
    public Theatre getTheatreById(Long id){
        return theatreRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Theatre not found with id: "+id));
    }
}

