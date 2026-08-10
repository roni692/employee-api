package com.example.employee_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.employee_api.model.Employee;
import com.example.employee_api.repository.EmployeeRepository;

@SpringBootApplication
public class EmployeeApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApiApplication.class, args);
	}

	@Bean
	CommandLineRunner loadData(EmployeeRepository repository) {
	    return args -> {

	        repository.save(new Employee(
	                null,
	                "John",
	                "IT",
	                120000
	        ));

	        repository.save(new Employee(
	                null,
	                "Sarah",
	                "Finance",
	                110000
	        ));

	        repository.save(new Employee(
	                null,
	                "Mike",
	                "IT",
	                130000
	        ));
	    };
	}
}
