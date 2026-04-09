package com.example.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.springboot.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	public List<Employee> findByEname(String ename);//userdefined methods
	//jpql query 
	//we will get all the salaries whose salary is greater than the given value
	@Query("SELECT e FROM Employee e WHERE e.esalary > :salary")
	List<Employee> findHighSalary(@Param("salary") long salary);
	
	

}
