package com.example.model;


public class UserEnquiry {

	private int enquiryId;
	
	private String customerName;
	private String phoneNo;
	private String email;
	private String propertyType;
	private String location;
	private double budget;
	private String status;
	private String leadStatus;
	private int userId;
	

	public UserEnquiry() {}
	
	public UserEnquiry(int enquiryId, String customerName, String phoneNo, String email, String propertyType,
			String location, double budget, String status, String leadStatus,int userId) {
		super();
		this.enquiryId = enquiryId;
		this.customerName = customerName;
		this.phoneNo = phoneNo;
		this.email = email;
		this.propertyType = propertyType;
		this.location = location;
		this.budget = budget;
		this.status = status;
		this.leadStatus = leadStatus;
		this.userId=userId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getEnquiryId() {
		return enquiryId;
	}
	public void setEnquiryId(int enquiryId) {
		this.enquiryId = enquiryId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPropertyType() {
		return propertyType;
	}
	public void setPropertyType(String propertyType) {
		this.propertyType = propertyType;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public double getBudget() {
		return budget;
	}
	public void setBudget(double budget) {
		this.budget = budget;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getLeadStatus() {
		return leadStatus;
	}
	public void setLeadStatus(String leadStatus) {
		this.leadStatus = leadStatus;
	}

}

