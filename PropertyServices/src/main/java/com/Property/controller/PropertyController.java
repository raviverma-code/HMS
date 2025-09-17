package com.Property.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.Property.Dto.ApiResponse;
import com.Property.Dto.PropertyDto;
import com.Property.Dto.RoomDto;
import com.Property.Entity.Property;
import com.Property.Entity.Room;
import com.Property.Entity.RoomsAvailability;
import com.Property.Service.PropertyService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/v1/property")
public class PropertyController {



	private PropertyService propertyService ;

	public PropertyController(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	//http://localhost:9091/api/v1/property/add-property
	
	
	@PostMapping(value = "/add-property" ,
			consumes = MediaType.MULTIPART_FORM_DATA_VALUE ,
			produces = MediaType.APPLICATION_JSON_VALUE)
	
	public  ResponseEntity<ApiResponse<PropertyDto>> addProperty(
		@RequestParam("property") String propertyJson ,
		@RequestParam("files")  MultipartFile[] files
		){
		
		ObjectMapper objectMapper = new ObjectMapper();
		PropertyDto dto = null ;
		
		try {
		dto = objectMapper.readValue(propertyJson,PropertyDto.class);
		}catch(JsonProcessingException e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		
		PropertyDto property = propertyService.addProperty(dto  , files);
		
		ApiResponse<PropertyDto> apiResponse = new ApiResponse<>();
	        apiResponse.setMessage("Data Added in Database");
	        apiResponse.setStatus(200);
	        apiResponse.setData(dto);
	        
	        return new ResponseEntity<>(apiResponse , HttpStatus.CREATED);
		
	} 
	
	// http://localhost:9091//api/v1/property/search-property?name=btm
	@GetMapping("/search-property")
	public ApiResponse searchProperty(@RequestParam String name , @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date ){
	ApiResponse<List<Property>> searchProperty = propertyService.searchProperty(name , date);
		return searchProperty ;
	}
	
//---------------------- Use in Booking Services--------------------------------	--------------------------
	
	@GetMapping("/property-id")
	
	public ApiResponse<PropertyDto> findPropertyById(@RequestParam long id){
		ApiResponse<PropertyDto> propertyById = propertyService.findPropertyById(id);
		return propertyById ;
	}
	
	@GetMapping("/room-available-room-id")
	public ApiResponse<List<RoomsAvailability>> getTotalRoomAvailable(@RequestParam long id){
		List<RoomsAvailability> totalRoomAvailable = propertyService.getTotalRoomAvailable(id);
		
		ApiResponse<List<RoomsAvailability>> response = new ApiResponse<>();
		response.setMessage("room Available data");
		response.setData(totalRoomAvailable);
		response.setStatus(200);
		return response ;
	}
	@GetMapping("/room-id")
	public ApiResponse<Room> getRoomType(@RequestParam long id){
		Room roomType = propertyService.getRoomType(id);
		
		ApiResponse<Room> response = new ApiResponse();
		response.setMessage("room type here ");
		response.setData(roomType);
		response.setStatus(200);
		
		return response;
		
	}
}
