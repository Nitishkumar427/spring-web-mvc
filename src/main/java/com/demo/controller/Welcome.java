package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Welcome {
	
	@GetMapping("/greet")
	public String greatWelcome() {
		return "Great! Your Spring Boot application is running successfully.";
	}
}
