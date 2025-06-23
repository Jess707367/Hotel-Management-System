package com.appsoft1.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appsoft1.project.model.Booking;


public interface BookingRepository extends JpaRepository<Booking, Long>  {

}
