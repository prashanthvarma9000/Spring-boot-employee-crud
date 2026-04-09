package com.example.springboot.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springboot.entity.Department;
import com.example.springboot.entity.Employee;
import com.example.springboot.exception.EmployeeNotFoundException;
import com.example.springboot.repository.DepartmentRepository;
import com.example.springboot.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeerepository;
	
	@Autowired
	private DepartmentRepository departmentRepository;

	/*
	 * @Override public Employee saveEmployee(Employee employee) { Employee employe
	 * = employeerepository.save(employee); return employe; }
	 */
	
	
	// this is for when we establish relationship for employee and department table
	@Override
	public Employee saveEmployee(Employee emp) {

	    if (emp.getDepartment() != null) {

	        int deptId = emp.getDepartment().getDeptid();

	        Optional<Department> optionalDept = departmentRepository.findById(deptId);

	        if (optionalDept.isPresent()) {

	            Department dept = optionalDept.get();

	            emp.setDepartment(dept);  // ✔ set department

	        } else {
	            throw new RuntimeException("Department not found");
	        }
	    }

	    return employeerepository.save(emp);  // ✔ save employee
	}

	@Override
	public List<Employee> getEmployees() {
		List<Employee> employees = employeerepository.findAll();
		return employees;
	}

	@Override
	public Employee updateEmployee(Employee employee, int eid) {
		Employee employe = employeerepository.findById(eid).orElse(null);
		if (employe != null) {
			employe.setEname(employee.getEname());
			employe.setEdesignation(employee.getEdesignation());
			employe.setEsalary(employee.getEsalary());
			return employeerepository.save(employe);
		}

		return null;
	}

	@Override
	public Employee getEmployeeById(int eid) {
		// Employee employee = employeerepository.findById(eid).isEmpty()
		if (employeerepository.findById(eid).isEmpty())
			throw new EmployeeNotFoundException("Employee not available");
		return employeerepository.findById(eid).get();
	}

	@Override
	public void deleteEmployeeById(int eid) {
		employeerepository.deleteById(eid);  

	}

	@Override
	public List<Employee> findByEname(String name) {
		List<Employee> employee = employeerepository.findByEname(name);
		return employee;
	}

	@Override
	public List<Employee> getHighSalary(long salary) {
		List<Employee> employee = employeerepository.findHighSalary(salary);
		return employee;
	}

}
