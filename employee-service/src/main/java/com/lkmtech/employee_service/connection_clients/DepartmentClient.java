package com.lkmtech.employee_service.connection_clients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.lkmtech.employee_service.dto.DepartmentDto;

@FeignClient(
        name = "DEPARTMENT-SERVICE",
        url = "http://localhost:8080", // remove url if using Eureka
        path = "/api/departments"
)
public interface DepartmentClient {

    @GetMapping("/{departmentCode}")
    DepartmentDto getDepartmentByCode(
            @PathVariable String departmentCode
    );
}
