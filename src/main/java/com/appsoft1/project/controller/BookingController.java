package com.appsoft1.project.controller;

import com.appsoft1.project.model.Booking;
import com.appsoft1.projects.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Show booking form
    @GetMapping("/booking")
    public String showBookingForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "booking"; // booking.html
    }

    // Handle form submission
    @PostMapping("/booking")
    public String submitBooking(@ModelAttribute Booking booking) {
        Booking savedBooking = bookingService.saveBooking(booking);
        return "redirect:/payment/" + savedBooking.getId();
    }

    // Show all bookings
    @GetMapping("/booking_list")
    public String listBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bList", bookings);
        return "booking_list"; // booking_list.html
    }

    // Show edit page
    @GetMapping("/booking_edit")
    public String showEditBooking(@RequestParam("id") Long id, Model model) {
        Booking booking = bookingService.getBookingById(id);
        model.addAttribute("booking", booking);
        return "booking_edit"; // booking_edit.html
    }

    // Handle update
    @PostMapping("/booking_edit")
    public String updateBooking(@ModelAttribute Booking booking) {
        bookingService.updateBooking(booking);
        return "redirect:/booking_list";
    }

    // Delete booking
    @GetMapping("/booking_delete")
    public String deleteBooking(@RequestParam("id") Long id) {
        bookingService.deleteBookingById(id);
        return "redirect:/booking_list";
    }
}
