package com.Property.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Property.Dto.ApiResponse;
import com.Property.Dto.PropertyDto;
import com.Property.Dto.RoomDto;
import com.Property.Entity.Area;
import com.Property.Entity.City;
import com.Property.Entity.Property;
import com.Property.Entity.PropertyPhotos;
import com.Property.Entity.Room;
import com.Property.Entity.RoomsAvailability;
import com.Property.Entity.State;
import com.Property.Repository.AreaRepository;
import com.Property.Repository.CityRepository;
import com.Property.Repository.PropertyPhotoRepository;
import com.Property.Repository.PropertyRepository;
import com.Property.Repository.RoomRepository;
import com.Property.Repository.RoomsAvailablityRepository;
import com.Property.Repository.StateRepository;
import com.amazonaws.services.s3.model.S3DataSource.Utils;

import ch.qos.logback.core.joran.util.beans.BeanUtil;

@Service
public class PropertyService {

	private PropertyRepository propertyRepository;
	private AreaRepository areaRepository;
	private CityRepository cityRepository;
	private StateRepository stateRepository;
	private PropertyPhotoRepository propertyPhotoRepository;
	private S3Service s3Service;
	private RoomsAvailablityRepository availabiltyRepository;
	private RoomRepository roomRepository ;

	public PropertyService(PropertyRepository propertyRepository, AreaRepository areaRepository,
			CityRepository cityRepository, StateRepository stateRepository,
			PropertyPhotoRepository propertyPhotoRepository, S3Service s3Service,
			RoomsAvailablityRepository availabiltyRepository , RoomRepository roomRepository) {
		this.propertyRepository = propertyRepository;
		this.areaRepository = areaRepository;
		this.cityRepository = cityRepository;
		this.stateRepository = stateRepository;
		this.propertyPhotoRepository = propertyPhotoRepository;
		this.s3Service = s3Service;
		this.availabiltyRepository = availabiltyRepository;
		this.roomRepository = roomRepository ;
	}

	public PropertyDto addProperty(PropertyDto dto, MultipartFile[] files) {

		Area area = areaRepository.findByName(dto.getArea());
		City city = cityRepository.findByName(dto.getCity());
		State state = stateRepository.findByName(dto.getState());

		Property property = new Property();
		property.setName(dto.getName());
		property.setNumberOfBathrooms(dto.getNumberOfBathrooms());
		property.setNumberOfBeds(dto.getNumberOfBeds()); 
		property.setNumberOfRooms(dto.getNumberOfRooms());
		property.setNumberOfGuestAllowed(dto.getNumberOfGuestAllowed());
		property.setArea(area);
		property.setCity(city);
		property.setState(state);

//	    State stateDetails = new State();
//	    stateDetails.setName(dto.getState());
//	    State id_S = stateRepository.save(stateDetails);
//	    
//	    property.setState(id_S);

		Property saveProperty = propertyRepository.save(property);

		// save files S3 and return Urls using S3Services

		List<String> fileUrls = s3Service.uploadFiles(files);

		for (String url : fileUrls) {
			PropertyPhotos photos = new PropertyPhotos();
			photos.setUrl(url);
			photos.setProperty(saveProperty);
			propertyPhotoRepository.save(photos);
		}

		dto.setUrls(fileUrls);
		return dto;
	}

	public ApiResponse<List<Property>> searchProperty(String name, LocalDate date) {
		List<Property> Properties = propertyRepository.searchProperty(name, date);

		ApiResponse<List<Property>> response = new ApiResponse<>();
		response.setMessage("All data are here :");
		response.setStatus(200);
		response.setData(Properties);

		return response;

	}

	public ApiResponse<PropertyDto> findPropertyById(long id) {
		Optional<Property> optProp = propertyRepository.findById(id);

		PropertyDto dto = new PropertyDto();

		if (optProp.isPresent()) {
			Property property = optProp.get();
			dto.setArea(property.getArea().getName());
			dto.setCity(property.getCity().getName());
			dto.setState(property.getState().getName());

			List<Room> rooms = property.getRooms();
			List<RoomDto> roomsDto = new ArrayList<>();
			for (Room room : rooms) {
				RoomDto roomDto = new RoomDto();
				BeanUtils.copyProperties(room, roomDto);
				roomsDto.add(roomDto);
			}

			dto.setRooms(roomsDto);
			BeanUtils.copyProperties(property, dto);

			ApiResponse<PropertyDto> response = new ApiResponse<>();
			response.setMessage("data matched");
			response.setData(dto);
			response.setStatus(200);
			return response;
		} 

		return null;
	}

	public List<RoomsAvailability> getTotalRoomAvailable(long id) {
		return availabiltyRepository.findByRoomsId(id);
	}

	public Room getRoomType(long id) {
      Room room = roomRepository.findById(id).get() ;
      return room ;
	}
}
