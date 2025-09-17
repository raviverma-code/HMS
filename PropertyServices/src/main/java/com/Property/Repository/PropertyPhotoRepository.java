package com.Property.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Property.Entity.PropertyPhotos;

public interface PropertyPhotoRepository extends JpaRepository<PropertyPhotos, Long> {

}
