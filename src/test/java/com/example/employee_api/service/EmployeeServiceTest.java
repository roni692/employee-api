package com.example.employee_api.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.employee_api.exception.EmployeeNotFoundException;
import com.example.employee_api.model.Employee;
import com.example.employee_api.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {


	@Mock
	private EmployeeRepository employeeRepository;
	
	@InjectMocks
	private EmployeeService employeeService;

	@Test
	void shouldReturnEmployeeById() {
		Employee employee = new Employee(1L,"John","Engineering",10000);
		
		when(employeeRepository.findById(1L)).
			thenReturn(Optional.of(employee));
		
		Employee emp = employeeService.getEmployeeById(1L);
		assertEquals("John",emp.getName());
		verify(employeeRepository).findById(1L);
	}
	
	@Test
	void shouldThrowExceptionEmployeeNotFound() {
		when(employeeRepository.findById(999L)).
		thenReturn(Optional.empty());
		
		assertThrows(EmployeeNotFoundException.class,
				()->employeeService.getEmployeeById(999L));
		
		verify(employeeRepository).findById(999L);
	}
	
	@Test
	void shouldSaveOrCreateEmployee() {
		Employee employee = new Employee(1L,"John","Engineering",10000);
		
		when(employeeRepository.save(employee)).thenReturn(employee);
		employee =employeeService.createEmployee(employee);
		assertEquals("John",employee.getName());
		verify(employeeRepository).save(employee);
	}
}
