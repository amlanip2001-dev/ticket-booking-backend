package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.dto.AuthResponse;
import com.ticketbooking.ticket_booking_backend.dto.LoginRequest;
import com.ticketbooking.ticket_booking_backend.dto.RegisterRequest;
import com.ticketbooking.ticket_booking_backend.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking_backend.model.Role;
import com.ticketbooking.ticket_booking_backend.model.User;
import com.ticketbooking.ticket_booking_backend.repository.UserRepository;
import com.ticketbooking.ticket_booking_backend.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;
    private final JwtService service;

    public AuthController(UserRepository userRepository, PasswordEncoder encoder, AuthenticationManager manager, JwtService service){
        this.userRepository=userRepository;
        this.encoder=encoder;
        this.manager=manager;
        this.service=service;
    }
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> requestRegistration(@Valid @RequestBody RegisterRequest request){

        if(userRepository.existsByEmail(request.getEmail()))
            throw new IllegalArgumentException("User Already exist with id:" +request.getEmail());
        User user=new User(request.getName(), request.getEmail(), request.getPhoneNumber(), encoder.encode(request.getPassword()), Role.ROLE_USER);
        userRepository.save(user);
        return new ResponseEntity<>(new AuthResponse(service.generateToken(user), user.getEmail(), user.getRole().name()), HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> authenticalSuccess(@Valid @RequestBody LoginRequest request){
        manager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        User user=userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new ResourceNotFoundException("No such user exist with username"+request.getEmail()));
        return ResponseEntity.ok(new AuthResponse(service.generateToken(user), user.getEmail(), user.getRole().name()));

    }
}
