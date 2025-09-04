package com.appsoft1.projects.service;

import com.appsoft1.project.model.Booking;
import java.util.List;

public interface BookingService {
    void deleteBooking(long id);

    Booking saveBooking(Booking booking);
    List<Booking> getAllBookings();
    Booking getBookingById(Long id);
    Booking updateBooking(Booking booking);
}
