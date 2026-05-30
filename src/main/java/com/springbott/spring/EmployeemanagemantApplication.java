package com.springbott.spring;

import com.springbott.spring.entity.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class EmployeemanagemantApplication {
	
	public static void main(String[] args) {
		
	 ApplicationContext Context = SpringApplication.run(EmployeemanagemantApplication.class, args);
	 
	}
}
