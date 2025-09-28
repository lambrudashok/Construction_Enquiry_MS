package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.UserEnquiry;
import com.example.service.EnquiryService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class EnquiryController {


	
	@Autowired
	EnquiryService enquiryser;


	//save enquiry
	@PostMapping("/add")
    public boolean addEnquiry(@RequestBody UserEnquiry enquiry) {
       return enquiryser.isAddUserEnquiry(enquiry);
    }
	
	//fetch single enquiry
	@GetMapping("/enquiry/{enquiryId}")
	public UserEnquiry getUserSingleEnquiry(@PathVariable int enquiryId){
		return enquiryser.getUserSingleEnquiry(enquiryId);
	}
	
	//fetch user enquiry data
	@GetMapping("/user/{userId}")
	public List<UserEnquiry> getEnquiryByUser(@PathVariable int userId){
		return enquiryser.getEnquiryByUser(userId);
	}
	
	//update enquiry
	@PutMapping("/update/{enquiryId}")
	public boolean isUpdateEnquiry(@RequestBody UserEnquiry enquiry,@PathVariable int enquiryId) {
		return enquiryser.isUpdateEnquiry(enquiry,enquiryId);
	}
	
	// delete enquiry
	@DeleteMapping("/delete/{enquiryId}")
	public boolean deleteUserEnquiry(@PathVariable int enquiryId) {
		return enquiryser.deleteUserEnquiry(enquiryId);
	}
	
	

}
