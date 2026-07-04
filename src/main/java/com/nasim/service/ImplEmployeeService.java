package com.nasim.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nasim.entity.Employee;
import com.nasim.repository.EmployeeRepository;
@Service
public class ImplEmployeeService implements EmployeeService{
	@Autowired
	private EmployeeRepository repo;

	@Override
	public Employee saveEmployee(Employee employee) {
		return repo.save(employee);
	}

	@Override
	public List<Employee> getAllEmployee() {
		return repo.findAll();
	}

	@Override
	public Employee getEmployeeById(Integer id) {
		Optional<Employee> employee =repo.findById(id);
		if(employee!=null) {
			return employee.get();
		}
		return null;
	}

	@Override
	public Employee updateEmployee(Integer id, Employee employee) {
		Employee exitEmployee =repo.findById(id).orElse(null);
		if(exitEmployee!=null) {
			exitEmployee.setEmpName(employee.getEmpName());
			exitEmployee.setEmpEmail(employee.getEmpEmail());
			exitEmployee.setPh_No(employee.getPh_No());
			exitEmployee.setDob(employee.getDob());
			exitEmployee.setEmpAddress(employee.getEmpAddress());
			return repo.save(exitEmployee);
		}
		return null;
	}

	@Override
	public void deleteEmployee(Integer id) {
		repo.deleteById(id);
	}

}
