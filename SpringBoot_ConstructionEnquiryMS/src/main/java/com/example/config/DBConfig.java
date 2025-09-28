package com.example.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration 
public class DBConfig {

	private DataSource datasource = null;
	
	public DBConfig(DataSource datasource) {
		this.datasource=datasource;
	}

    @Bean
    public JdbcTemplate jdbcTemplate() {
		return new JdbcTemplate(datasource);
	}
    
    
	
	
}
