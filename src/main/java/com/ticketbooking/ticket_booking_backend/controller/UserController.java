package com.ticketbooking.ticket_booking_backend.controller;


import com.ticketbooking.ticket_booking_backend.model.User;
import com.ticketbooking.ticket_booking_backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){

        User user=userService.getUserById(id);

        if(user == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(userService.getUserById(id));
    }
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User newUser){
        User savedUser=userService.createUser(newUser);

        return ResponseEntity.status(HttpStatus.CREATED).header("Custom_Header", "UserCreated").body(savedUser);
    }
}
