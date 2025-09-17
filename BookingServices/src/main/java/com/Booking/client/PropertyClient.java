package com.Booking.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Booking.dto.ApiResponse;
import com.Booking.dto.PropertyDto;
import com.Booking.dto.RoomAvailability;
import com.Booking.dto.RoomDto;


@FeignClient(name = "PROPERTYSERVICES")
public interface PropertyClient {

	@GetMapping("/api/v1/property/property-id")
	public ApiResponse<PropertyDto> findPropertyById(@RequestParam long id);
	
	
	@GetMapping("/api/v1/property/room-available-room-id")
	public ApiResponse<List<RoomAvailability>> getTotalRoomAvailable(@RequestParam long id);
	
	@GetMapping("/api/v1/property/room-id")
	public ApiResponse<RoomDto> getRoomType(@RequestParam long id);
} 
