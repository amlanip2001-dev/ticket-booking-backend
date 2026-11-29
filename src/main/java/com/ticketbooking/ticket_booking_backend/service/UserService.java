package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.User;
import com.ticketbooking.ticket_booking_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(User user){
        return userRepository.save(user);
    }
    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() ->new ResourceNotFoundException("User not found with:" +id));

    }
}
