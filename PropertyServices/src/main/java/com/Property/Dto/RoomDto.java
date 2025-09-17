package com.Property.Dto;

import jakarta.persistence.Column;

public class RoomDto {

    private int id ;
	
	private String roomtypes ;
	
	private String basePrice ;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRoomtypes() {
		return roomtypes;
	}

	public void setRoomtypes(String roomtypes) {
		this.roomtypes = roomtypes;
	}

	public String getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(String basePrice) {
		this.basePrice = basePrice;
	}
	
}
