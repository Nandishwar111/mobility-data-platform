package com.project.mobility_data_platform.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

	
	@GetMapping("/")
	public String home() {
		return "Welcome Home!!";
	}

}
