package com.employee.servicedaoimpl;

import java.io.Serializable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.entity.Employee;
import com.employee.servicedao.DaoService;
@Repository
public class Reposatory implements DaoService{
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public String createEmployee(Employee employee) {
		Session session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
		Serializable i=0;
		Serializable n=session.save(employee);
		if(i==n) {
			return null;
		}
		transaction.commit();
		return "CREATED SUCCESFULLY..";
	}

	@Override
	public Employee getEmployee(int id) {
		return sessionFactory.openSession().get(Employee.class, id);
	}

	@Override
	public String deleteEmployee(int id) {
		Session session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
		Employee employee=session.get(Employee.class, id);
		if(employee==null) {
			return null;
		}
		session.delete(employee);
		transaction.commit();
		return "DELETED SUCCESFULLY..";
	}

	@Override
	public String updateEmployee(Employee employee) {
		Session session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
		Employee employee2=session.get(Employee.class, employee.getEmpId());
		if(employee2==null) {
			return null;
		}
		employee2.setEmpName(employee.getEmpName());
		employee2.setEmpAddress(employee.getEmpAddress());
		employee2.setEmpDepartment(employee.getEmpDepartment());
		employee2.setEmpSalary(employee.getEmpSalary());
		session.update(employee2);
		transaction.commit();
		return "UPDATED SUCCESFULLY..";
	}

}
