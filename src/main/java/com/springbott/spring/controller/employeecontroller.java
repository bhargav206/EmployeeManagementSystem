package com.springbott.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbott.spring.EmployeemanagemantApplication;
import com.springbott.spring.entity.employee;
import com.springbott.spring.repository.EmployeeRepo;


@Controller


public class employeecontroller {
	@Autowired
	 private  EmployeeRepo repo;

    
    @GetMapping("/")
    public String firstpage()
    {
		return "first";
    	
    }
    @GetMapping("/login")
    public String firstpage1()
    {
    	return "login";
    	
    }
}



