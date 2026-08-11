package com.example.employee_api.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.InjectMocks;

import com.example.employee_api.exception.EmployeeNotFoundException;
import com.example.employee_api.model.Employee;
import com.example.employee_api.repository.EmployeeRepository;
import com.example.employee_api.service.EmployeeService;


@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {

	@Mock
	private EmployeeService employeeService;
	
	@InjectMocks
	private EmployeeController employeeController;
	   

	@Autowired
	private MockMvc mockMvc;
	
	@Test
	void shouldGetEmployeeById() throws Exception {
		Employee employee =
                new Employee(1L, "John", "Engineering", 10000);
		when(employeeService.getEmployeeById(1L))
        .thenReturn(employee);
		
		mockMvc.perform(get("/employees/1"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.name").value("John"))
        .andExpect(jsonPath("$.department").value("Engineering"));
		verify(employeeService).createEmployee(org.mockito.ArgumentMatchers.
				any(Employee.class));
	
	}
	
	@Test
	void shouldRejectInvalidEmployee() throws Exception {

	    mockMvc.perform(
	            post("/employees")
	                .contentType("application/json")
	                .content("""
	                    {
	                        "name": "",
	                        "department": "Engineering",
	                        "salary": 10000
	                    }
	                    """))
	            .andExpect(status().isBadRequest());
	}
	@Test
	void shouldCreateEmployees() throws Exception {

	    Employee employee =
	            new Employee(1L, "John", "Engineering", 10000);

	    when(employeeService.createEmployee(any(Employee.class)))
	            .thenReturn(employee);

	    mockMvc.perform(
	            post("/employees")
	                    .contentType("application/json")
	                    .content("""
	                        {
	                            "name": "John",
	                            "department": "Engineering",
	                            "salary": 10000
	                        }
	                        """))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.name").value("John"))
	            .andExpect(jsonPath("$.department").value("Engineering"))
	            .andExpect(jsonPath("$.salary").value(10000));

	    verify(employeeService).createEmployee(any(Employee.class));
	}
	
	@Test
	void shouldUpdateEmployee() throws Exception {

	    Employee employee =
	            new Employee(1L, "John Updated", "IT", 120000);

	    when(employeeService.updateEmployee(
	            eq(1L),
	            any(Employee.class)))
	            .thenReturn(employee);

	    mockMvc.perform(
	            put("/employees/1")
	                    .contentType("application/json")
	                    .content("""
	                        {
	                            "name": "John Updated",
	                            "department": "IT",
	                            "salary": 120000
	                        }
	                        """))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.name").value("John Updated"))
	            .andExpect(jsonPath("$.department").value("IT"))
	            .andExpect(jsonPath("$.salary").value(120000));

	    verify(employeeService)
	            .updateEmployee(eq(1L), any(Employee.class));
	}
	
	@Test
	void shouldGetEmployeeByIds() throws Exception {
		Employee employee =
                new Employee(1L, "John", "Engineering", 10000);
		when(employeeService.getEmployeeById(1L))
        .thenReturn(employee);
		
		try {
			mockMvc.perform(get("/employees/1"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("John"))
			.andExpect(jsonPath("$.department").value("Engineering"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		verify(employeeService).getEmployeeById(1L);
	}
	
	@Test
	void shouldGet404() throws Exception {
		Employee employee =
                new Employee(1L, "John", "Engineering", 10000);
		when(employeeService.getEmployeeById(999L))
        .thenThrow((new EmployeeNotFoundException(999L)));
		
		mockMvc.perform(get("/employees/999"))
		.andExpect(status().isNotFound());
		
		verify(employeeService).getEmployeeById(1L);
	}
	@Test
	void shouldCreateEmployee() {
		 Employee employee =
	                new Employee(1L, "John", "Engineering", 10000);

	        when(employeeService.createEmployee(employee))
	                .thenReturn(employee);

	        ResponseEntity<Employee> response =
	                employeeController.createEmployee(employee);

	        assertEquals("John", response.getBody().getName());

	        verify(employeeService).createEmployee(employee);
	}
	
	@Test
	void shouldDeleteEmployee() throws Exception {

	    when(employeeService.deleteEmployee(1L))
	            .thenReturn(true);

	    mockMvc.perform(delete("/employees/1"))
	            .andExpect(status().isNoContent());

	    verify(employeeService).deleteEmployee(1L);
	}
	
	@Test
	void shouldReturn404WhenDeletingUnknownEmployee() throws Exception {

	    when(employeeService.deleteEmployee(999L))
	            .thenReturn(false);

	    mockMvc.perform(delete("/employees/999"))
	            .andExpect(status().isNotFound());

	    verify(employeeService).deleteEmployee(999L);
	}

}
