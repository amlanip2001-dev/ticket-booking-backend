package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.*;
import com.ticketbooking.ticket_booking_backend.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowService {
    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final ShowSeatRepository showSeatRepository;

    public ShowService(ShowRepository showRepository,MovieRepository movieRepository, ScreenRepository screenRepository, SeatRepository seatRepository, ShowSeatRepository showSeatRepository){
        this.showRepository=showRepository;
        this.movieRepository=movieRepository;
        this.screenRepository=screenRepository;
        this.seatRepository=seatRepository;
        this.showSeatRepository=showSeatRepository;
    }

    @Transactional
    public Show createShow(Long movieId, Long screenId, Show show){
        Movie movie=movieRepository.findById(movieId).orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: "+movieId));
        Screen screen=screenRepository.findById(screenId).orElseThrow(() -> new ResourceNotFoundException("Screen not available with id: "+screenId));
        show.setMovie(movie);
        show.setScreen(screen);
        Show savedShow=showRepository.save(show);

        List<Seat> screenSeats=seatRepository.findByScreenId(screenId);
        List<ShowSeat> showSeats=new ArrayList<>();

        for(Seat seat: screenSeats){
            showSeats.add(new ShowSeat(savedShow, seat, SeatStatus.AVAILABLE, savedShow.getTicketPrice()));
        }
        showSeatRepository.saveAll(showSeats);
        return savedShow;
    }
    public List<ShowSeat> getSeatsForShow(Long showId){
        return showSeatRepository.findByShowId(showId);
    }
    public List<Show> getAllShows(){
        return showRepository.findAll();
    }
    public List<Show> getShowByMovie(Long movieId){
        return showRepository.findByMovieId(movieId);
    }
}
