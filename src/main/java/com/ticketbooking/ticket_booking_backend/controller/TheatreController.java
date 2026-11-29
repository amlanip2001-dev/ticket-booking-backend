package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.model.Screen;
import com.ticketbooking.ticket_booking_backend.model.Seat;
import com.ticketbooking.ticket_booking_backend.model.Theatre;
import com.ticketbooking.ticket_booking_backend.service.ScreenService;
import com.ticketbooking.ticket_booking_backend.service.SeatService;
import com.ticketbooking.ticket_booking_backend.service.TheatreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
public class TheatreController {

    private final TheatreService theatreService;
    private final ScreenService screenService;
    private final SeatService seatService;

    public TheatreController(TheatreService theatreService, ScreenService screenService, SeatService seatService){
        this.theatreService=theatreService;
        this.screenService=screenService;
        this.seatService=seatService;
    }

    @PostMapping
    public Theatre addTheatre(@RequestBody Theatre theatre){
        return theatreService.addTheatre(theatre);
    }

    @GetMapping
    public List<Theatre> getAllTheatre(){
        return theatreService.getAllTheatres();
    }

    @PostMapping("/{theatreId}/screens")
    public Screen addScreen(@PathVariable Long theatreId,  @RequestBody  Screen screen){
        return screenService.addScreenToTheatre(theatreId, screen);
    }

    @GetMapping("/{theatreId}/screens")
    public List<Screen> getScreenByTheatre(@PathVariable Long theatreId){
        return screenService.getScreenByTheatre(theatreId);
    }

    @PostMapping("/screens/{screenId}/seats")
    public List<Seat> generateSeats(
            @PathVariable Long screenId,
            @RequestParam int rows,
            @RequestParam int seatsPerRows,
            @RequestParam (defaultValue = "REGULAR") String seatType){
        return seatService.generateSeatForScreen(screenId, rows, seatsPerRows, seatType);
    }

}
