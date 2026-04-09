package com.example.springboot.service;

import com.example.springboot.entity.Department;

public interface DepartmentService {

	public Department saveDepartment(Department department);

	public Department getDepartmentById(int deptid);

}
