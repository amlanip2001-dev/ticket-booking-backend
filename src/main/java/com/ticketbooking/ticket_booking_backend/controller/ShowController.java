package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.model.Show;
import com.ticketbooking.ticket_booking_backend.model.ShowSeat;
import com.ticketbooking.ticket_booking_backend.service.ShowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {
    private final ShowService showService;

    public ShowController(ShowService showService){
        this.showService=showService;
    }

    @PostMapping
    public Show createShow(@RequestParam Long movieId, @RequestParam Long screenId, @RequestBody Show show){
        return showService.createShow(movieId, screenId, show);
    }

    @GetMapping
    public List<Show> getAllShow(){
        return showService.getAllShows();
    }

    @GetMapping("/movie/{movieId}")
    public List<Show> getShowsByMovieId(@PathVariable Long movieId){
        return showService.getShowByMovie(movieId);
    }

    @GetMapping("/{showId}/seats")
    public List<ShowSeat> getShowSeats(@PathVariable Long showId){
        return showService.getSeatsForShow(showId);
    }
}
