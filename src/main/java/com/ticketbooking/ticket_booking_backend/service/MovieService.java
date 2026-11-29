package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.Movie;
import com.ticketbooking.ticket_booking_backend.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository=movieRepository;
    }
    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }
    public List<Movie> getAllMovie(){
        return movieRepository.findAll();
    }
    public Movie getMovie(Long id){
        return movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: "+id));
    }
    public Movie updateMovie(Long id, Movie updatedDetails){
        Movie existingMovie= getMovie(id);
        existingMovie.setTitle(updatedDetails.getTitle());
        existingMovie.setGenre(updatedDetails.getGenre());
        existingMovie.setDurationMinutes(updatedDetails.getDurationMinutes());
        existingMovie.setLanguage(updatedDetails.getLanguage());
        return movieRepository.save(existingMovie);
    }
    public void deleteMovie(Long id){
        Movie delete=getMovie(id);
        movieRepository.delete(delete);
    }
}
