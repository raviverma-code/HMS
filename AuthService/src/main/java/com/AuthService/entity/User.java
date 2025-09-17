package com.AuthService.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name="user")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id ;
	@Column(name="name" , nullable = true , unique = true )
	private String name ;
	@Column(name="username" , nullable = true , unique = true )
	private String username ;
	@Column(name="password" , nullable = true  )
	private String password ;
	@Column(name="mobile" , nullable = true , unique = true )
	private String mobile ;
	@Column(name="email" , nullable = true , unique = true )
	private String email ;
	
	private String role ;
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
