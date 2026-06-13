package com.onlineVotingSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication

@OpenAPIDefinition(
		info = @Info(
			title = "Spring Boot REST API Online Voting System Application Documentation",
			description = "Spring Boot REST API Documentation",
			version = "v1.0",
			contact = @Contact(
					name = "Mohd Shahrukh",
					email = "mohdshahrukh2520@gmail.com"
					)
))
public class OnlineVotingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineVotingSystemApplication.class, args);
	}

}

