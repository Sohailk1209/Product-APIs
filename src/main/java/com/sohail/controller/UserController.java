package com.sohail.controller;

import org.springframework.web.bind.annotation.RestController;

import com.sohail.entity.User;
import com.sohail.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class UserController 
{
	private final UserService userService;
	public UserController(UserService userService) { this.userService = userService;}
	
	
	@PostMapping("/signin")
	public boolean signin(@RequestBody User user) 
	{
		User existingUser = userService.findById(user.getEmail());
		if(existingUser != null) return false;
		
		LocalDateTime dateOfCreation = LocalDateTime.now();
		user.setDateOfCreation(dateOfCreation);
		
		userService.save(user);
		return true;
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String email , @RequestParam String password)
	{
		User verifyUser = userService.findById(email);
		if(verifyUser == null || !verifyUser.getPassword().equals(password))
		{
			return null;
		}
		return verifyUser.getName();
	}
	
//	@GetMapping("/logOut")
//	public boolean logOut(HttpServletRequest request) {
//		HttpSession httpSession = request.getSession(false);;
//		if(httpSession != null) httpSession.invalidate();
//		return true;
//	}
	
}
