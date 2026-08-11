package com.example.employee_api.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.employee_api.exception.EmployeeNotFoundException;
import com.example.employee_api.model.Employee;
import com.example.employee_api.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	public Employee updateEmployee(Long id, Employee updateEmployee) {
		Employee existingEmployee = getEmployeeById(id);
		
		if(existingEmployee == null) {
			return null;
		}
		
		existingEmployee.setDepartment(updateEmployee.getDepartment());
		existingEmployee.setName(updateEmployee.getName());
		existingEmployee.setSalary(updateEmployee.getSalary());
		
		return employeeRepository.save(existingEmployee);
	}
    public Page<Employee> getEmployees(Pageable page) {
    	return employeeRepository.findAll(page);
    }
	
    public Employee getEmployeeById(Long id) {
    	return employeeRepository.
    			findById(id).
    			orElseThrow(() -> new EmployeeNotFoundException(id));
    }
    
    public boolean deleteEmployee(Long id) {
    	if(!employeeRepository.existsById(id)) {
    		return false;
    	}
    	employeeRepository.deleteById(id);
    	
    	return true;
    	
    }
    
    public List<Employee> getEmployeeByDepartment(String departName) {
    	return employeeRepository.findByDepartment(departName);
    }
    
    public List<Employee> getEmployeesBySalary(double salary){
    	return employeeRepository.findBySalaryGreaterThan(salary);
    }
    
    public List<Employee> getEmployeeByDeptSalary(String department, double salary){
    	return employeeRepository.findByDepartmentAndSalaryGreaterThan(department, salary);
    }
    
    public List<Employee> searchByName(String name){
    	return employeeRepository.findByNameContaining(name);
    }
    
    public Long countEmployees() {
    	return employeeRepository.countEmployees();
    }
    
    public List<Object[]> countEmployeesByDepartment() {
        return employeeRepository.countEmployeesByDepartment();
    }
    
    public Page<Employee> searchEmployees(
            String department,
            double minSalary,
            Pageable pageable) {

        return employeeRepository.searchEmployees(
                department,
                minSalary,
                pageable);
    }
    
    public Page<Employee> searchEmployee(
            String department,
            Double minSalary,
            Double maxSalary,
            Pageable pageable) {

        return employeeRepository.searchEmployee(
                department,
                minSalary,
                maxSalary,
                pageable);
    }
}
