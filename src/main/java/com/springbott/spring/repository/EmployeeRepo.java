package com.springbott.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;

import com.springbott.spring.entity.employee;

public interface EmployeeRepo extends JpaRepository<employee, Long> {

}
