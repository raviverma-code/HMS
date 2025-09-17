package com.Property.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Property.Entity.City;


public interface CityRepository extends JpaRepository<City, Long> {
 
	City  findByName(String name);
}
