package com.Booking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Booking.entity.BookingDate;

public interface BookingDateRespository extends JpaRepository<BookingDate, Long> {

}
