package com.Property;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PropertyServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(PropertyServicesApplication.class, args);
	}

}
