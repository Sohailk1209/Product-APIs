package com.sohail.service;

import org.springframework.stereotype.Service;

import com.sohail.entity.User;
import com.sohail.repo.UserRepo;

@Service
public class UserService 
{
	private final UserRepo userRepo;
	public UserService(UserRepo userRepo) {	this.userRepo = userRepo;}
	
	public User findById(String email) {
		return userRepo.findById(email).orElse(null);
	}
	
	public void save(User user) {
		userRepo.save(user);
	}

}
