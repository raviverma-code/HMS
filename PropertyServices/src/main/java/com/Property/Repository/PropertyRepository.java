package com.Property.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Property.Entity.Property;

public interface PropertyRepository extends JpaRepository<Property, Long> {

	@Query("""
			
			Select Distinct p
			from Property p
			join p.rooms r
			join RoomsAvailability ra ON ra.rooms = r
			
			
			where (
			LOWER(p.city.name) LIKE LOWER(CONCAT ('%' , :name , '%')) OR 
			LOWER(p.area.name) LIKE LOWER(CONCAT ('%' , :name , '%')) OR 
			LOWER(p.state.name) LIKE LOWER(CONCAT ('%' , :name , '%')) 
			)
			AND ra.availableDate = :date
			AND ra.availableCount > 0
			
			""")
	//inner join p.rooms r
//	join RoomsAvailability ra on ra.rooms = r
	//, @Param("date") LocalDate date
	
	List<Property> searchProperty (@Param("name") String name , @Param("date") LocalDate date  );
	
	
	
}
