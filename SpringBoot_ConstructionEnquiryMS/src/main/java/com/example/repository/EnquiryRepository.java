package com.example.repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;
import com.example.model.UserEnquiry;

@Repository
public class EnquiryRepository {


	@Autowired
	JdbcTemplate template;


	
	//save enquiry
	public boolean isAddUserEnquiry(UserEnquiry user) {
		int x = template.update("insert into enquiry values ('0',?,?,?,?,?,?,?,?,?)", new PreparedStatementSetter() {
			
			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, user.getCustomerName());
				ps.setString(2, user.getPhoneNo());
				ps.setString(3, user.getEmail());
				ps.setString(4, user.getPropertyType());
				ps.setString(5, user.getLocation());
				ps.setDouble(6, user.getBudget());
				ps.setString(7, user.getStatus());
				ps.setString(8, user.getLeadStatus());
				ps.setInt(9, user.getUserId());
				
			}
		});
		
		return (x>0)? true:false;
	}
	
	
	//fetch single enquiry
	public UserEnquiry getUserSingleEnquiry(int enquiryId){
		return template.query("Select * from enquiry where enquiry_Id=?",new Object[] {enquiryId}, rs ->{
			if(rs.next()) {
				UserEnquiry enq = new UserEnquiry();
				enq.setUserId(rs.getInt("enquiry_id"));
				enq.setCustomerName(rs.getString("customer_name"));
				enq.setPhoneNo(rs.getString("phone_no"));
				enq.setEmail(rs.getString("email"));
				enq.setPropertyType(rs.getString("property_type"));
	            enq.setLocation(rs.getString("location"));
	            enq.setBudget(rs.getDouble("budget"));
	            enq.setStatus(rs.getString("status"));
	            enq.setLeadStatus(rs.getString("lead_status"));
	            return enq;
			}
			return null;
		});
		
	}
	
	
	
	//fetch user enquiry data
	public List<UserEnquiry> getEnquiryByUser(int userId){
		List<UserEnquiry> user ;
		try {
			user= template.query("select * from enquiry where user_id=? and status <> 'Delete'",new Object[] {userId}, (rs, rownum)->{
			UserEnquiry enquiry = new UserEnquiry();
			
            enquiry.setEnquiryId(rs.getInt("enquiry_id"));
            enquiry.setCustomerName(rs.getString("customer_name"));
            enquiry.setPhoneNo(rs.getString("phone_no"));
            enquiry.setEmail(rs.getString("email"));
            enquiry.setPropertyType(rs.getString("property_type"));
            enquiry.setLocation(rs.getString("location"));
            enquiry.setBudget(rs.getDouble("budget"));
            enquiry.setStatus(rs.getString("status"));
            enquiry.setLeadStatus(rs.getString("lead_status"));
            return enquiry;
		
		});
		return user;	
		}catch(Exception e) {
			System.out.println(e);
			return null;
		}
	}
	
	
	
	//update enquiry
	public boolean isUpdateEnquiry(UserEnquiry enquiry,int enquiryId) {
		try {
			System.out.println("\n\n\nupdate come here");
			String qry = "update enquiry set customer_name=?, phone_no=?, email=?, property_type=?, location=?, budget=?, "
					+ "status=?, lead_status=?, user_id=? where enquiry_id=?";
			
			int x = template.update(qry,enquiry.getCustomerName(),enquiry.getPhoneNo(),enquiry.getEmail(),enquiry.getPropertyType(),
					enquiry.getLocation(),enquiry.getBudget(),enquiry.getStatus(),enquiry.getLeadStatus(),enquiry.getUserId(),enquiryId);
			return (x>0)?true:false;
			
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println(e);
			return false;
		}
		
	}
	
	
	//delete enquiry
	public boolean deleteUserEnquiry(int enquiryId) {
	    int x = template.update("Update enquiry set status = ? WHERE enquiry_id=?","Delete", enquiryId);
	    return (x > 0) ? true:false;
	    
	}




}
