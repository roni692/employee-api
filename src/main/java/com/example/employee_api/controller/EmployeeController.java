package com.example.employee_api.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.employee_api.model.Employee;
import com.example.employee_api.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping
	public Page<Employee> getEmployees(@RequestParam(required = false) String department,
	        @RequestParam(required = false) Double minSalary,
	        @RequestParam(required = false) Double maxSalary,Pageable page) {
		return employeeService.searchEmployee(department,
	            minSalary,
	            maxSalary,
	            page);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeId(@PathVariable Long id) {
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}
	
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody @Valid Employee employee){
		Employee emp = employeeService.createEmployee(employee);
		
		return ResponseEntity.ok(emp);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,@RequestBody Employee employee){
		Employee updatedEmployee = employeeService.updateEmployee(id, employee);
		
		 if (updatedEmployee == null) {
		        return ResponseEntity.notFound().build();
		    }
		return ResponseEntity.ok(updatedEmployee);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Employee> deleteEmployee(@PathVariable Long id){
		boolean deleted = employeeService.deleteEmployee(id);
		
		if(!deleted) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/search")
	public List<Employee> getEmployeesByDepartment(@RequestParam String department, @RequestParam double salary){
		return employeeService.getEmployeeByDeptSalary(department, salary);	 
	}
	
	@GetMapping("/salary")
	public List<Employee> getEmployeeBySalary(@RequestParam double salary){
		return employeeService.getEmployeesBySalary(salary);
	}
	
	@GetMapping("/name")
	public List<Employee> searchByName(
	        @RequestParam String name) {
	    return employeeService.searchByName(name);
	}
	
	@GetMapping("/count")
	public Long countEmployees() {
		return employeeService.countEmployees();
	}
	
	@GetMapping("/count-by-department")
	public List<Object[]> countEmployeesByDepartment() {
	    return employeeService.countEmployeesByDepartment();
	}
	
	@GetMapping("/searchEmployees")
	public Page<Employee> searchEmployees(
	        @RequestParam String department,
	        @RequestParam double minSalary,
	        Pageable pageable) {

	    return employeeService.searchEmployees(
	            department,
	            minSalary,
	            pageable);
	}
}
