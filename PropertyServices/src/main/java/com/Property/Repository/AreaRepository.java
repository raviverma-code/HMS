package com.Property.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Property.Entity.Area;


public interface AreaRepository extends JpaRepository<Area, Long >{
   Area findByName(String name);
}
