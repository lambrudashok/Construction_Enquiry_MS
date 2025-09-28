package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.model.UserEnquiry;
import com.example.repository.EnquiryRepository;

@Service
public class EnquiryService {

	
	@Autowired
	EnquiryRepository enquiryrepo;

	
	//save enquiry
	public boolean isAddUserEnquiry(UserEnquiry user) {
		return enquiryrepo.isAddUserEnquiry(user);
	}
	
	//fetch single enquiry
	public UserEnquiry getUserSingleEnquiry(int enquiryId){
		return enquiryrepo.getUserSingleEnquiry(enquiryId);
	}
	
	//fetch user enquiry data
	public List<UserEnquiry> getEnquiryByUser(int userId){
		return enquiryrepo.getEnquiryByUser(userId);
	}
	
	//update enquiry
	public boolean isUpdateEnquiry(UserEnquiry enquiry,int enquiryId) {
		return enquiryrepo.isUpdateEnquiry(enquiry,enquiryId);
	}
	
	
	// delete enquiry
	public boolean deleteUserEnquiry(int enquiryId) {
		return enquiryrepo.deleteUserEnquiry(enquiryId);
	}
	
	
	
}
