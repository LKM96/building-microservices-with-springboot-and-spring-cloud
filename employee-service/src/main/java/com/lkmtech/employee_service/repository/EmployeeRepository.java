package com.lkmtech.employee_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lkmtech.employee_service.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	

}
