package com.emp.empsystem.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.emp.empsystem.entity.Employee;

public interface EmpRepo extends JpaRepository<Employee, Long> {

}
