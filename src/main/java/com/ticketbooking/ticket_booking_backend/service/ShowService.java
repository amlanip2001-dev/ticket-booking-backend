package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.dto.ShowResponse;
import com.ticketbooking.ticket_booking_backend.dto.ShowSeatResponse;
import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.*;
import com.ticketbooking.ticket_booking_backend.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    private ShowResponse mapToShowResponse(Show show){
        return new ShowResponse(show.getId(),
                show.getMovie().getTitle(),
                show.getMovie().getGenre(),
                show.getMovie().getLanguage(),
                show.getMovie().getDurationMinutes(),
                show.getScreen().getTheatre().getName(),
                show.getScreen().getTheatre().getCity(),
                show.getScreen().getName(),
                show.getShowTime(),
                show.getTicketPrice());
    }
    private ShowSeatResponse mapToShowSeatResponse(ShowSeat showSeat){
        return new ShowSeatResponse(showSeat.getId(),
                showSeat.getSeat().getSeatNumber(),
                showSeat.getSeat().getSeatType(),
                showSeat.getPrice(),
                showSeat.getStatus()
                );
    }
    public Page<ShowResponse> searchShows(String city, String movieTitle, Pageable pageable){
        boolean hasCity= (city !=null && !city.isBlank());
        boolean hasTitle= (movieTitle !=null && !movieTitle.isBlank());

        Page<Show> shows;
        if(hasCity && hasTitle){
            shows=showRepository.findByScreenTheatreCityIgnoreCaseAndMovieTitleContainingIgnoreCase(city, movieTitle, pageable);
        } else if (hasCity) {
            shows=showRepository.findByScreenTheatreCityIgnoreCase(city, pageable);
        }
        else if(hasTitle){
            shows=showRepository.findByMovieTitleContainingIgnoreCase(movieTitle, pageable);
        }
        else
            shows=showRepository.findAll(pageable);
        return shows.map(this::mapToShowResponse);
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
    public List<ShowSeatResponse> getSeatsByShow(Long showId){
        boolean exist=showRepository.existsById(showId);
        if(!exist)
            throw new ResourceNotFoundException("Show not found with id:"+showId);
        return showSeatRepository.findById(showId).stream().map(this::mapToShowSeatResponse).toList();
    }
    public List<Show> getAllShows(){
        return showRepository.findAll();
    }
    public List<Show> getShowByMovie(Long movieId){
        return showRepository.findByMovieId(movieId);
    }
}
