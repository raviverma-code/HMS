package com.Booking.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name="bookingDate")
public class BookingDate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	
	private LocalDate date ;
	
	@ManyToOne
	@JoinColumn(name="booking_id")
	private Bookings bookings ;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Bookings getBookings() {
		return bookings;
	}

	public void setBookings(Bookings bookings) {
		this.bookings = bookings;
	}
	
}
