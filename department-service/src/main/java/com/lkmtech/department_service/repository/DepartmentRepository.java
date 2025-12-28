package com.lkmtech.department_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lkmtech.department_service.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
	
//	@Query("SELECT * FROM departments WHERE departmentCode = ?1")
	Department findByDepartmentCode(String departmentCode);

}
