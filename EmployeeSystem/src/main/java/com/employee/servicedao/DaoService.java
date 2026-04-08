package com.employee.servicedao;

import com.employee.entity.Employee;

public interface DaoService {

	String createEmployee(Employee employee);

	Employee getEmployee(int id);

	String deleteEmployee(int id);

	String updateEmployee(Employee employee);

}
