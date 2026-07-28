package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Handson 2 (Hibernate Query Language) - permanent employees
    @Query("SELECT e FROM Employee e WHERE e.permanent = true")
    List<Employee> getAllPermanentEmployees();

    // Native query - salary above threshold
    @Query(value = "SELECT * FROM employee WHERE em_salary > :min", nativeQuery = true)
    List<Employee> getEmployeesWithSalaryGreaterThan(double min);

    // Aggregation in HQL
    @Query("SELECT AVG(e.salary) FROM Employee e WHERE e.department.name = :dept")
    Double averageSalaryOfDepartment(String dept);
}
