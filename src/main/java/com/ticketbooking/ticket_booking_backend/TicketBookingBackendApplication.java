package com.ticketbooking.ticket_booking_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TicketBookingBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketBookingBackendApplication.class, args);
	}

}
