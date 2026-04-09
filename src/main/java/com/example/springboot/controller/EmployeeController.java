package com.example.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot.entity.Employee;
import com.example.springboot.service.EmployeeService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeservice;
	
	@PostMapping("/save")
	public Employee saveEmployee(@RequestBody @Valid Employee employee) {
		Employee employe = employeeservice.saveEmployee(employee);
		return employe;
		
	}
	@GetMapping("/{eid}")
	public Employee getEmployeeById(@PathVariable int eid) {
		Employee employe = employeeservice.getEmployeeById(eid);
		return employe;
		
	}
	@GetMapping("/employess")
	public List<Employee> getEmployees(){
		List<Employee> employees = employeeservice.getEmployees();
		return employees;
		
	}
	@PutMapping("/{eid}")
	public Employee updateEmployee(@PathVariable  int eid,  @RequestBody @Valid Employee employee) {
		Employee employe = employeeservice.updateEmployee(employee, eid);
		return employe;
		
	}
	@DeleteMapping("/{eid}")
	 public void deleteEmployee(@PathVariable int eid) {
		 employeeservice.deleteEmployeeById(eid);
	 }
	@GetMapping("/name/{name}")
	public List<Employee> findByEname(@PathVariable String name){
		List<Employee>employee = employeeservice.findByEname(name);
		return employee;
		
	}
	
	@GetMapping("/highsalary/{salary}")
	public List<Employee> getHighSalary(@PathVariable long salary) {
	    return employeeservice.getHighSalary(salary);
	}
	

}
