package com.Property.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Property.Entity.RoomsAvailability;
import java.util.List;


public interface RoomsAvailablityRepository extends JpaRepository<RoomsAvailability, Long> {

	public  List<RoomsAvailability> findByRoomsId(long id);
}
