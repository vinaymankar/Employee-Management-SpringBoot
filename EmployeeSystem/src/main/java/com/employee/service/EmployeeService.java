package com.employee.service;

import org.springframework.http.ResponseEntity;

import com.employee.dto.EmployeeDTO;
import com.employee.entity.Employee;

public interface EmployeeService {

	String createEmployee(Employee employee);

	EmployeeDTO getEmployee(int id);

	String deleteEmployee(int id);

	String updateEmployee(Employee employee);

}
