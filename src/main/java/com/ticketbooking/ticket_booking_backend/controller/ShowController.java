package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.dto.ShowResponse;
import com.ticketbooking.ticket_booking_backend.dto.ShowSeatResponse;
import com.ticketbooking.ticket_booking_backend.model.Show;
import com.ticketbooking.ticket_booking_backend.model.ShowSeat;
import com.ticketbooking.ticket_booking_backend.service.ShowService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<ShowSeatResponse>> getShowSeats(@PathVariable Long showId){
        return ResponseEntity.ok(showService.getSeatsByShow(showId));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ShowResponse>> searchShows(@RequestParam(required = false) String city, @RequestParam(required = false) String movieTitle, @PageableDefault(size = 10, sort = "showTime", direction = Sort.Direction.ASC)Pageable pageable){
        return ResponseEntity.ok(showService.searchShows(city, movieTitle,pageable));
    }
}
