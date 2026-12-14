package com.ticketbooking.ticket_booking_backend.repository;

import com.ticketbooking.ticket_booking_backend.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    List<Show> findByMovieId(Long movieId);
    List<Show> findByScreenId(Long screenId);
    Page<Show> findByScreenTheatreCityIgnoreCase(String city, Pageable pageable);
    Page<Show> findByMovieTitleContainingIgnoreCase(String movieTitle, Pageable pageable);
    Page<Show> findByScreenTheatreCityIgnoreCaseAndMovieTitleContainingIgnoreCase(String city, String movieTitle, Pageable pageable);

}
