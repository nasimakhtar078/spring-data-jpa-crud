package com.nasim.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nasim.entity.Employee;
import com.nasim.service.EmployeeService;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService serv;
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
		Employee saveEmployee =serv.saveEmployee(employee);
		return new ResponseEntity<>(saveEmployee,HttpStatus.CREATED);
	}
	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> employee = serv.getAllEmployee();
		return new ResponseEntity<>(employee,HttpStatus.OK);
	}
	@GetMapping("/getById/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id){
		Employee empl =serv.getEmployeeById(id);
		return new ResponseEntity<>(empl,HttpStatus.OK);
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id,@RequestBody Employee employee) {
		Employee emp =serv.updateEmployee(id, employee);
		return new ResponseEntity<>(emp,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public void deleteEmployee(@PathVariable Integer id) {
	 serv.deleteEmployee(id);
	}
}
