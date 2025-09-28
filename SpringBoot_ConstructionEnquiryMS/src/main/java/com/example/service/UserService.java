package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.UserRegistration;
import com.example.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepo;
	

	public int checkUserValidate(UserRegistration user) {
		return userRepo.checkUserValidate(user);
	}
	
	public boolean isRegisterUser(UserRegistration register) {
		return userRepo.isRegisterUser(register);
	}
}
