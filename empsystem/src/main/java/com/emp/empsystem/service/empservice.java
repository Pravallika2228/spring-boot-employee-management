package com.emp.empsystem.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emp.empsystem.entity.Employee;
import com.emp.empsystem.repositary.EmpRepo;

@Service
public class empservice {
	
	@Autowired
	EmpRepo empRepo;
	//add employee
	public String addEmployee(Employee employee) {
		empRepo.save(employee);
		return "Employee added successfully";
	}
	//View employee
	public Iterable<Employee> viewEmployee() {
		return empRepo.findAll();
	}
	//Find employee by ID
	public Optional<Employee> findEmployeeById(long id) {
		return empRepo.findById(id);
	}
	//Delete employee
	public String deleteEmployee(long id) {
		empRepo.deleteById(id);
		return "Employee deleted successfully";
	}
	//Update employee
	public Employee updateEmployee(long id) {
		return empRepo.findById(id).get();
	}
}
