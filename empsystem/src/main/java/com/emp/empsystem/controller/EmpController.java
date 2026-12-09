package com.emp.empsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.emp.empsystem.entity.Employee;
import com.emp.empsystem.service.empservice;

@Controller
public class EmpController {
	@Autowired 
	empservice empservice1;
	@GetMapping("/")
	public String index() {
		return "index";
	}
	@GetMapping("/viewemployees")
	public String viewEmployee(Model model) {
		model.addAttribute("employees",empservice1.viewEmployee());
		return "viewemployee";
	}
	@GetMapping("/searchById")
	public String searchById(@RequestParam(required = false) Long id, Model model) {
		if (id != null) {
			empservice1.findEmployeeById(id).ifPresentOrElse(
					employee -> model.addAttribute("employee", employee),
					() -> model.addAttribute("notFound", true));
		}
		return "searchById";
	}
	@GetMapping("/addemployee")
	public String addEmployee(Employee employee) {
		return "addemployee";
	}
	
	@PostMapping("/addemployee")
	public String addEmployee1(Employee employee) {
		empservice1.addEmployee(employee);
		return "redirect:/addemployee";
	}
	@GetMapping("/deleteemployee/{id}")
	public String deleteEmployee(@PathVariable long id) {
		empservice1.deleteEmployee(id);
		return "redirect:/viewemployees";
	}
	@GetMapping("/updateemployee/{id}")
	public String updateEmployee(@PathVariable long id, Model model) {
		Employee employee = empservice1.updateEmployee(id);
		model.addAttribute("employee", employee);
		return "updateemployee";
	}
	
	@PostMapping("/updateemployee")
	public String updateEmployee1(Employee employee) {
		empservice1.addEmployee(employee);
		return "redirect:/viewemployees";
	}
}
