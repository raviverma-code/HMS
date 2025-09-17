package com.AuthService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AuthService.entity.User;

public interface UserRespository extends JpaRepository<User, Long> {

	User findByUsername(String username);
	User findByEmail(String email);
	boolean existsByUsername(String username);
	boolean existsByEmail(String email);
}
