package com.example.employee_api.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.employee_api.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	 List<Employee> findByDepartment(String department);
	 
	 List<Employee> findBySalaryGreaterThan(double salary);
	 
	 List<Employee> findByDepartmentAndSalaryGreaterThan(String department, double salary);
	 
	 List<Employee> findByNameContaining(String name);
	 
	 List<Employee> findBySalaryBetween(double minSalary, double maxSalary);
	 
	 List<Employee> findByDepartmentOrderBySalaryDesc(String department);
	 
	 List<Employee> findBySalaryLessThan(double salary);

	 // B
	 List<Employee> findByDepartmentIn(List<String> departments);

	 // C
	 List<Employee> findByNameStartingWith(String name);

	 // D
	 List<Employee> findByDepartmentOrderBySalaryAsc(String department);
	 
	 @Query("Select e From Employee e Where e.salary > :salary")
	 List<Employee> findEmployeeWithSalaryGreaterThan(@Param("salary") double salary);

	 @Query("Select count(e) From Employee e")
	 Long countEmployees();
	 
	 @Query("Select avg(e.salary) From Employee e")
	 double avgSalary(@Param("salary") double salary);
	 
	 @Query("Select max(e.salary) From Employee e")
	 double maxSalary(@Param("salary") double salary);
	 
	 @Query("Select min(e.salary) From Employee e")
	 double minSalary(@Param("salary") double salary);
	 
	 //Count Employee By Department
	 @Query("Select e.department, Count(e) From Employee e Group By e.department")
	 List<Object[]> countEmployeesByDepartment();
	 
	 @Query("Select e FROM Employee e WHERE e.department = :department AND e.salary > :minSalary")
	 Page<Employee> searchEmployees(@Param("department") String department, @Param("minSalary") double minSalary, Pageable pageable);

	 @Query("""
			    SELECT e
			    FROM Employee e
			    WHERE (:department IS NULL OR e.department = :department)
			      AND (:minSalary IS NULL OR e.salary >= :minSalary)
			      AND (:maxSalary IS NULL OR e.salary <= :maxSalary)
			""")
			Page<Employee> searchEmployee(
			        @Param("department") String department,
			        @Param("minSalary") Double minSalary,
			        @Param("maxSalary") Double maxSalary,
			        Pageable pageable);
}
