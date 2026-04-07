package com.sohail.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class Main 
{
	@RequestMapping("/")
	public String home() {
		return "Welcome To Product APIs";
	}
	
}
