package com.employee.serviceimpl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dto.EmployeeDTO;
import com.employee.entity.Employee;
import com.employee.service.EmployeeService;
import com.employee.servicedao.DaoService;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class EmployeeServieceImpl implements EmployeeService{
	
	@Autowired
	private DaoService daoService;

	@Override
	public String createEmployee(Employee employee) {
		String str=daoService.createEmployee(employee);
		if(str==null) {
			log.warn("Employee does not created : {}",employee);
			return null;
		}
		log.info("Employee Created Succesfully..");
		return str;
	}

	@Override
	public EmployeeDTO getEmployee(int id) {
		
		Employee emp=daoService.getEmployee(id);
		
		
		if(emp==null){
			log.warn("Employee Does Not Exist Of ID : {}",id);
			return null;
		}
		//EmployeeDTO empDto = new EmployeeDTO();
//		empDto.setEmpId(emp.getEmpId());
//		empDto.setEmpName(emp.getEmpName());
//		empDto.setEmpAddress(emp.getEmpAddress());
		ModelMapper mapper= new ModelMapper();
		EmployeeDTO empDto= mapper.map(emp, EmployeeDTO.class);
		log.info("Employee : {}",emp);
		return empDto;
	}

	@Override
	public String deleteEmployee(int id) {
		
			String str=daoService.deleteEmployee(id);
			if(str==null) {
				log.warn("Employee Does Not Exist Of ID : {}",id);
				return null;
			}
			log.info("Employee Deleted Succesfully Of ID : {}",id);
			return str;
		
	}

	@Override
	public String updateEmployee(Employee employee) {
		 
		String str=daoService.updateEmployee(employee);
		if(str==null) {
			log.warn("Employee Does Not Exist Of ID : {}",employee.getEmpId());
			return null;
		}
		log.info("Employee Updated Succesfully : {}",employee);
		return str;
	}

}
