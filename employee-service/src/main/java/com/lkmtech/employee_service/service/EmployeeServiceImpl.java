package com.lkmtech.employee_service.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lkmtech.employee_service.dto.APIResponseDto;
import com.lkmtech.employee_service.dto.DepartmentDto;
import com.lkmtech.employee_service.dto.EmployeeDto;
import com.lkmtech.employee_service.entity.Employee;
import com.lkmtech.employee_service.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	private EmployeeRepository employeeRepository;
	
	private RestTemplate restTemplate;
	
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository, RestTemplate restTemplate) {
		super();
		this.employeeRepository = employeeRepository;
		this.restTemplate = restTemplate;
	}

	@Override
	public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
		
	    Employee employee = new Employee(
	            employeeDto.getId(),
	            employeeDto.getFirstName(),
	            employeeDto.getLastName(),
	            employeeDto.getEmail(),
	            employeeDto.getDepartmentCode()
	    );
	    
	    Employee savedEmployee = employeeRepository.save(employee);
	    
	    EmployeeDto savedEmployeeDto = new EmployeeDto(
	            savedEmployee.getId(),
	            savedEmployee.getFirstName(),
	            savedEmployee.getLastName(),
	            savedEmployee.getEmail(),
	            savedEmployee.getDepartmentCode()
	    );
	    
		return savedEmployeeDto;
	}

	@Override
	public APIResponseDto getEmployeeById(Long id) {
		
		Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		
	    ResponseEntity<DepartmentDto> responseEntity =  restTemplate.getForEntity("http://localhost:8080/api/departments/" + employee.getDepartmentCode(), DepartmentDto.class);
	    
	    DepartmentDto departmentDto = responseEntity.getBody();
		
		EmployeeDto employeeDto = new EmployeeDto(
				employee.getId(),
				employee.getFirstName(),
				employee.getLastName(),
				employee.getEmail(),
				employee.getDepartmentCode()
				);
		
		APIResponseDto apiResponseDto = new APIResponseDto();
		apiResponseDto.setEmployee(employeeDto);
		apiResponseDto.setDepartment(departmentDto);
		
		return apiResponseDto;
	}

}
