package com.nasim.service;

import java.util.List;

import com.nasim.entity.Employee;

public interface EmployeeService {
	
	public Employee saveEmployee(Employee employee);
	
	public List<Employee> getAllEmployee();
	
	public Employee getEmployeeById(Integer id);
	
	public Employee updateEmployee(Integer id,Employee employee);
	
	public void deleteEmployee(Integer id);

}
