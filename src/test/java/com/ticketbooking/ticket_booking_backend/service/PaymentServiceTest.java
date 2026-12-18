package com.ticketbooking.ticket_booking_backend.service;


import com.ticketbooking.ticket_booking_backend.dto.BookingResponse;
import com.ticketbooking.ticket_booking_backend.dto.PaymentRequest;
import com.ticketbooking.ticket_booking_backend.dto.PaymentResponse;
import com.ticketbooking.ticket_booking_backend.model.*;
import com.ticketbooking.ticket_booking_backend.repository.BookingRepository;
import com.ticketbooking.ticket_booking_backend.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.access.AccessDeniedException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest{

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private BookingService bookingService;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void processPayment_whenAlreadyPaid_throwsException(){
        User user= new User();
        user.setId(10L);

        PaymentRequest request=new PaymentRequest();
        request.setBookingId(1L);
        request.setPaymentMethod(PaymentMethod.UPI);
        request.setSimulateSuccess(true);

        Booking booking=new Booking();
        booking.setId(1L);
        booking.setUser(user);
        booking.setStatus(BookingStatus.PENDING);

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(paymentRepository.existsByBookingIdAndPaymentStatus(1L, PaymentStatus.SUCCESS))
                .thenReturn(true);

        assertThrows(IllegalStateException.class, () -> {
            paymentService.processPayment(request, user);
        });

        verify(paymentRepository, never()).save(any(Payment.class));
    }

    @Test
    void processPayment_whenBookingExpired_throwsException(){
        User user= new User();
        user.setId(10L);

        PaymentRequest request=new PaymentRequest();
        request.setBookingId(1L);
        request.setPaymentMethod(PaymentMethod.UPI);
        request.setSimulateSuccess(true);

        Booking booking=new Booking();
        booking.setId(1L);
        booking.setUser(user);
        booking.setStatus(BookingStatus.EXPIRED);

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(paymentRepository.existsByBookingIdAndPaymentStatus(1L, PaymentStatus.SUCCESS))
                .thenReturn(false);
        assertThrows(IllegalStateException.class, () -> paymentService.processPayment(request, user));
        verify(paymentRepository, never()).save(any(Payment.class));
    }

    @Test
    void processPayment_whenUserMismatch_throwsAccessDenied(){
        User owner=new User();
        owner.setId(10L);

        User intruder=new User();
        intruder.setId(99L);

        PaymentRequest request=new PaymentRequest();
        request.setBookingId(1L);

        Booking booking=new Booking();
        booking.setId(1L);
        booking.setUser(owner);
        booking.setStatus(BookingStatus.PENDING);

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        assertThrows(AccessDeniedException.class, () -> paymentService.processPayment(request, intruder));
        verify(paymentRepository, never()).save(any(Payment.class));
    }
    @Test
    void processPayment_whenSimulateSuccessTrue_confirmsBooking(){
        User user=new User();
        user.setId(10L);

        PaymentRequest request=new PaymentRequest();
        request.setBookingId(1L);
        request.setPaymentMethod(PaymentMethod.CREDIT_CARD);
        request.setSimulateSuccess(true);

        Booking booking=new Booking();
        booking.setId(1L);
        booking.setUser(user);
        booking.setTotalAmount(500.0);
        booking.setStatus(BookingStatus.PENDING);

        BookingResponse confirmedResponse= mock(BookingResponse.class);
        when(confirmedResponse.getStatus()).thenReturn(BookingStatus.CONFIRMED);

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(paymentRepository.existsByBookingIdAndPaymentStatus(1L, PaymentStatus.SUCCESS))
                .thenReturn(false);
        when(bookingService.confirmBooking(1L,10L)).thenReturn(confirmedResponse);
        when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        PaymentResponse response=paymentService.processPayment(request, user);
        assertEquals(PaymentStatus.SUCCESS, response.getPaymentStatus());
        assertEquals(BookingStatus.CONFIRMED, response.getBookingStatus());
        assertNull(response.getFailureReason());
        verify(paymentRepository, times(1)).save(any(Payment.class));
        verify(bookingService, times(1)).confirmBooking(1L, 10L);

    }

}