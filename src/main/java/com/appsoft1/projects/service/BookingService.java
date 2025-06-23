package com.appsoft1.projects.service;

import com.appsoft1.project.model.Booking;
import com.appsoft1.project.model.Room;

import java.util.List;

public interface BookingService {
	
	void deleteBookingById(Long id);

	    Booking saveBooking(Booking booking);
	    List<Booking> getAllBookings();
	    Booking getBookingById(Long id);             // fetch booking by id for edit form
	    Booking updateBooking(Booking booking);     // update booking details
	}

