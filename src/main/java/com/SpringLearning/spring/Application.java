package com.SpringLearning.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class Application {
	

	public static void main(String[] args) {
		
		 // Load .env file before Spring context starts
	    Dotenv dotenv = Dotenv.load();

	    // Set env variables as system properties (optional, so Spring Boot picks them)
	    System.setProperty("DB_USERNAME", dotenv.get("DB_USERNAME"));
	    System.setProperty("DB_PASSWORD", dotenv.get("DB_PASSWORD"));
	    
		SpringApplication.run(Application.class, args);
	}

}
