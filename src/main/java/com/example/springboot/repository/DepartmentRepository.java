package com.example.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springboot.entity.Department;
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer>{

}
