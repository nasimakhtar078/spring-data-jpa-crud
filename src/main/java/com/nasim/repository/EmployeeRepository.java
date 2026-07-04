package com.nasim.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nasim.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{

}
