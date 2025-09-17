 package com.Booking.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Booking.Repository.BookingDateRespository;
import com.Booking.Repository.BookingRepository;
import com.Booking.client.PropertyClient;
import com.Booking.dto.ApiResponse;
import com.Booking.dto.BookingDto;
import com.Booking.dto.PropertyDto;
import com.Booking.dto.RoomDto;
import com.Booking.entity.BookingDate;
import com.Booking.entity.Bookings;
import com.Booking.dto.RoomAvailability;

//--------------------logger---------------------


@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {

    
	
	@Autowired
	private PropertyClient propertyClient ;
	
	@Autowired
	private BookingRepository bookingRepository ;

	@Autowired
	private BookingDateRespository bookingDateRespository;
	
	 // http://localhost:3600/api/v1/booking/add-to-cart

	@PostMapping("/add-to-cart")
	public ApiResponse<List<String>>cart(@RequestBody BookingDto bookingDto){
		
        ApiResponse<List<String>> apiResponse = new ApiResponse<>();
		
		List<String> messages = new ArrayList<>();
		
		ApiResponse<PropertyDto> propertyById = propertyClient.findPropertyById(bookingDto.getPropertyId());
		ApiResponse<RoomDto> roomType = propertyClient.getRoomType(bookingDto.getRoomId());
		ApiResponse<List<RoomAvailability>> totalRoomAvailable = propertyClient.getTotalRoomAvailable(bookingDto.getRoomId());

		List<RoomAvailability> roomAvailable = totalRoomAvailable.getData();
		
		for(LocalDate date : bookingDto.getDate()) {
			
			boolean isAvailable = false ;
			
			for(RoomAvailability ra : roomAvailable) {
				if(ra.getAvailableDate().equals(date) && ra.getAvailableCount()>0) {
					isAvailable = true ;
					break ;
				}
			}
			System.out.println("Date " + date + " available: " + isAvailable);
			
			if(!isAvailable) {
				messages.add("room not available "+ date);
				apiResponse.setMessage("Sold Out");
		 		 apiResponse.setStatus(500);
		 		 apiResponse.setData(messages);
		 		 return apiResponse;
		 		 
			}
		}
		
		//Save it to Booking Table with status pending
		
		Bookings booking = new Bookings();
		booking.setName(bookingDto.getName());
		booking.setEmail(bookingDto.getEmail());
		booking.setMobile(bookingDto.getMobile());
		booking.setPropertyName(propertyById.getData().getName());
		booking.setTotalPrice(bookingDto.getPrice()*bookingDto.getTotalNigths()); // Doubt on logic
		booking.setStatus("Pending");
		Bookings saveBooking = bookingRepository.save(booking);

		// save Booking date on table 
		
		for(LocalDate date:bookingDto.getDate()) {
			BookingDate bookingDate = new BookingDate();
			bookingDate.setDate(date);
			bookingDate.setBookings(saveBooking);
			bookingDateRespository.save(bookingDate);
			
		}
		
		return null ;
		
	}
	
	

}
