package com.Property.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Property.Entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {

}
