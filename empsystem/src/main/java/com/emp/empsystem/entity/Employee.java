package com.emp.empsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	@Id
	long empid;
	String empname;
	String empdept;
	
	public Employee() {
		
	}
	public Employee(long empid, String empname, String empdept) {
		this.empid = empid;
		this.empname = empname;
		this.empdept = empdept;
	}
	public long getEmpid() {
		return empid;
	}
	public void setEmpid(long empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public String getEmpdept() {
		return empdept;
	}
	public void setEmpdept(String empdept) {
		this.empdept = empdept;
	}
	
}
