package com.lkmtech.department_service.service;

import org.springframework.stereotype.Service;

import com.lkmtech.department_service.dto.DepartmentDto;
import com.lkmtech.department_service.entity.Department;
import com.lkmtech.department_service.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
	
	private DepartmentRepository departmentRepository;
	
	public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
		super();
		this.departmentRepository = departmentRepository;
	}

	@Override
	public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
		
		//convert DTO to entity
		
		Department department = new Department(
				departmentDto.getId(),
				departmentDto.getDepartmentName(),
				departmentDto.getDepartmentCode(),	
				departmentDto.getDepartmentDescription()
				);
		
		Department savedDepartment = departmentRepository.save(department);
		
		DepartmentDto savedDepartmentDto = new DepartmentDto(
				savedDepartment.getId(),
				savedDepartment.getDepartmentName(),
				savedDepartment.getDepartmentCode(),
				savedDepartment.getDepartmentDescription()
				);
		
		return savedDepartmentDto;
	}

	@Override
	public DepartmentDto getDepartmentByCode(String departmentCode) {
		
		Department department = departmentRepository.findByDepartmentCode(departmentCode);
		
		DepartmentDto departmentDto = new DepartmentDto(
				department.getId(),
				department.getDepartmentName(),
				department.getDepartmentCode(),
				department.getDepartmentDescription()
				);
				
		return departmentDto;
		
	}

}
