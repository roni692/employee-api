package com.example.employee_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;	

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Name is required")
	private String name;
	@NotBlank(message = "Department is required")
	private String department;
	@Min(value = 1, message = "Salary must be greater than 0")
	private double salary;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setDepartment(String department) {
		this.department = department;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public String getName() {
		return name;
	}
	
	public String getDepartment() {
		return department;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public Long getId() {
		return id;
	}
	
	public Employee() {
	}
	
	public Employee(Long id, String name, String department, double salary) {
	    this.id = id;
	    this.name = name;
	    this.department = department;
	    this.salary = salary;
	}	
}
