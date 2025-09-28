package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.UserRegistration;
import com.example.service.UserService;

@RestController
@RequestMapping("/validate")
@CrossOrigin(origins = "http://localhost:3000")
public class UserValidation {
	
	@Autowired
	UserService userSer;
	
	@PostMapping("/userlogin")
	public int checkUserValidate(@RequestBody UserRegistration user) {
		return userSer.checkUserValidate(user);
	}
	
	
	@PostMapping("/userregister")
	public boolean isRegisterUser(@RequestBody UserRegistration register) {
		return userSer.isRegisterUser(register);
	}
	
	

}
