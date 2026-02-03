package com.globalneo.moviebooking.controllers;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @PostMapping
    public String bookTicket() {
        return "Ticket booked";
    }

    @GetMapping("/{bookingId}")
    public String getBookingDetails() {
        return "Booking details";
    }
}