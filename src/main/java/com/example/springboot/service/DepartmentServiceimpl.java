package com.example.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springboot.entity.Department;
import com.example.springboot.entity.Employee;
import com.example.springboot.repository.DepartmentRepository;

@Service
public class DepartmentServiceimpl implements DepartmentService {

	@Autowired
	private DepartmentRepository deptrepository;

	@Override
	public Department saveDepartment(Department department) {
		  if (department.getEmployees() != null) {
	            for (Employee emp : department.getEmployees()) {
	                emp.setDepartment(department);
	            }
	        }

		return deptrepository.save(department);
	}

	@Override
	public Department getDepartmentById(int deptid) {
		Department dept = deptrepository.findById(deptid).get();
		return dept;
	}

}
