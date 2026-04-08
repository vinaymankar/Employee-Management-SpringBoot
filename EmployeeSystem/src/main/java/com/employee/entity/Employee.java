package com.employee.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Entity
@Data
@Table(name = "EmployeeOfEMS")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "empId")
	@JsonProperty("id")
	private int empId;
	
	@JsonProperty("name")
	private String empName;
	
	@JsonProperty("address")
	private String empAddress;
	
	@JsonProperty("salary")
	private double empSalary;
	
	@JsonProperty("dept")
	private String empDepartment;
	
}
