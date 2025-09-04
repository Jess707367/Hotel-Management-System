package com.appsoft1.project.controller;

import com.appsoft1.project.model.Booking;
import com.appsoft1.projects.service.BookingService; // Correct package import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/booking") // All booking routes prefixed with /booking
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Show booking form
    @GetMapping
    public String showBookingForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "booking"; // booking.html
    }

    // Handle form submission
    @PostMapping
    public String submitBooking(@ModelAttribute Booking booking) {
        Booking savedBooking = bookingService.saveBooking(booking);
        return "redirect:/payment/" + savedBooking.getId();
    }

    // List all bookings
    @GetMapping("/list")
    public String listBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bList", bookings);
        return "booking_list"; // booking_list.html
    }


    @PostMapping("/edit/{id}")  // Accept ID in URL
    public String updateBooking(@PathVariable("id") Long id, @ModelAttribute Booking booking) {
        booking.setId(id);  // Make sure ID is set
        bookingService.updateBooking(booking);
        return "redirect:/booking/list";
    }

    // Handle update
    @PostMapping("/edit")
    public String updateBooking(@ModelAttribute Booking booking) {
        bookingService.updateBooking(booking);
        return "redirect:/booking/list";
    }

    // Delete booking - FIXED
    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable("id") long id) {
        bookingService.deleteBooking(id);
        return "redirect:/booking/list";
    }
}

