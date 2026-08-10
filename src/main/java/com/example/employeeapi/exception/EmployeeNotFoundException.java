package com.example.employeeapi.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;

public class EmployeeNotFoundException extends RuntimeException {

	public EmployeeNotFoundException(Long id) {
		super("Employee not found with id:"+ id);
	}
	

}
