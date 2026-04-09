package com.example.springboot.service;

import java.util.List;

import com.example.springboot.entity.Employee;

public interface EmployeeService {
	
	public Employee saveEmployee(Employee employee);
	public Employee getEmployeeById(int eid);
	public List<Employee> getEmployees();
	public Employee updateEmployee(Employee employee, int eid);
	public void deleteEmployeeById(int eid);
	public List<Employee> findByEname(String name);
	public List<Employee> getHighSalary(long salary);
	
	

}
