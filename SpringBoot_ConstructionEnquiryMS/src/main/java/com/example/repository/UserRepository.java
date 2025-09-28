package com.example.repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;
import com.example.model.UserRegistration;

@Repository
public class UserRepository {


	@Autowired
	JdbcTemplate template;

  
	public int checkUserValidate(UserRegistration user) {
		
		String sql="select user_id from userlogin where email=? and password=?";
		
		List<Integer> results = template.query(
		        sql,(rs, rowNum) -> rs.getInt("user_id"),
		        user.getEmail(),
		        user.getPassword()
		    );

		    if (results.isEmpty()) {
		        return -1; // no user found
		    } else {
		        return results.get(0); // return user_id
		    }
		
	}
	
	public boolean isRegisterUser(UserRegistration register) {
		String qry = "insert into userlogin values ('0',?,?,?)";
		int x = template.update(qry, new PreparedStatementSetter() {
			
			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, register.getUsername());
				ps.setString(2, register.getEmail());
				ps.setString(3, register.getPassword());
				
			}
		});
		return (x>0)?true:false;
	}
		
		



}
