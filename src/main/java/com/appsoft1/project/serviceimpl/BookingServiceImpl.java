package com.appsoft1.project.serviceimpl;

import com.appsoft1.project.Repository.BookingRepository;
import com.appsoft1.project.model.Booking;
import com.appsoft1.projects.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking getBookingById(Long id) {
        Optional<Booking> optionalBooking = bookingRepository.findById(id);
        return optionalBooking.orElse(null); // or throw exception if preferred
    }

    @Override
    public Booking updateBooking(Booking booking) {
        if (!bookingRepository.existsById(booking.getId())) {
            throw new RuntimeException("Booking not found with id " + booking.getId());
        }
        return bookingRepository.save(booking); // save() works for both save and update
    }

    @Override
    public void deleteBooking(long id) {
        bookingRepository.deleteById(id);
    }
}
