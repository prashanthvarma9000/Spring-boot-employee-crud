package com.example.springboot.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Employee {
	@Id
	@GeneratedValue
	private int eid;
	@NotBlank(message = "Name should not be empty")
	private String ename;
	@NotBlank(message = "designation should not be empty")
	private String edesignation;
	@NotNull(message = "salary should not be empty")
	private Long esalary;
	@ManyToOne
	@JoinColumn(name = "dept_id")
	private Department department;
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getEdesignation() {
		return edesignation;
	}
	public void setEdesignation(String edesignation) {
		this.edesignation = edesignation;
	}
	public Long getEsalary() {
		return esalary;
	}
	public void setEsalary(Long esalary) {
		this.esalary = esalary;
	}
	public Employee(int eid, String ename, String edesignation, Long esalary) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.edesignation = edesignation;
		this.esalary = esalary;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", edesignation=" + edesignation + ", esalary=" + esalary
				+ "]";
	}
	

}
