package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.EmployeeDTO;
import com.employee.entity.Employee;
import com.employee.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/reg")
	public ResponseEntity<String> registerEmployee(@RequestBody Employee employee) {
		String str=employeeService.createEmployee(employee);
		if(str==null) 
			return new ResponseEntity<String>("Failed To Register Employee..", HttpStatus.BAD_REQUEST);
		
		return new ResponseEntity(str, HttpStatus.CREATED);
	}
	
	@GetMapping("/log/{id}")
	public ResponseEntity<?> loginEmployee(@PathVariable("id") int id) {
		EmployeeDTO empDto=employeeService.getEmployee(id);
		if(empDto==null)
			return new ResponseEntity("Employee ID : +"+id+" Not Found..", HttpStatus.NOT_FOUND);
		
		
		return new ResponseEntity(empDto, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteEMployee(@PathVariable("id") int id) {
		
		String str=employeeService.deleteEmployee(id);
		if(str==null) 
			return new ResponseEntity<String>("Failed To Delete Employee..", HttpStatus.NOT_ACCEPTABLE);
		
		return new ResponseEntity(str, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateEmployee(@RequestBody Employee employee) {
		
		String str=employeeService.updateEmployee(employee);
		if(str==null) 
			return new ResponseEntity("Failed To Update Employee..", HttpStatus.NOT_FOUND);
		
		return new ResponseEntity(str, HttpStatus.ACCEPTED);
	}
	
}
