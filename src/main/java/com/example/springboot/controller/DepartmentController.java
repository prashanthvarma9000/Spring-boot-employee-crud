package com.example.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot.entity.Department;
import com.example.springboot.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	@Autowired
	private DepartmentService deptservice;
	@PostMapping("/save")
	public Department saveDepartment(@RequestBody Department department) {
		 Department depat= deptservice.saveDepartment(department);
		return depat;
		
	}
	@GetMapping("/{id}")
	public Department getDepartmentbyid(@PathVariable int id) {
		Department department = deptservice.getDepartmentById(id);
		return department;
		
	}

}
