package com.lkmtech.employee_service.service;

import com.lkmtech.employee_service.dto.APIResponseDto;
import com.lkmtech.employee_service.dto.EmployeeDto;

public interface EmployeeService {
	
	EmployeeDto saveEmployee(EmployeeDto employeeDto);
	
	APIResponseDto getEmployeeById(Long id);
	
}
