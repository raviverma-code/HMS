package com.Booking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Booking.entity.Bookings;

public interface BookingRepository extends JpaRepository<Bookings, Long> {

}
