package com.lkmtech.employee_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lkmtech.employee_service.dto.APIResponseDto;
import com.lkmtech.employee_service.dto.EmployeeDto;
import com.lkmtech.employee_service.service.EmployeeService;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {

	private  EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}
	
	@PostMapping
	public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto){
		EmployeeDto savedEmployeeDto = employeeService.saveEmployee(employeeDto);
		return new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
		
	}
	
	@GetMapping("{id}")
	public ResponseEntity<APIResponseDto> getEmployeeById(@PathVariable("id") Long id){
		APIResponseDto employeeDto = employeeService.getEmployeeById(id);
		return new ResponseEntity<>(employeeDto, HttpStatus.OK);	
	}
}
