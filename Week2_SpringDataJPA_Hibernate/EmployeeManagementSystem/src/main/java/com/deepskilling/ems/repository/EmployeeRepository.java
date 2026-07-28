package com.deepskilling.ems.repository;

import com.deepskilling.ems.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/** Exercises 3, 5, 6. */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Derived query methods
    List<Employee> findByNameContainingIgnoreCase(String fragment);
    List<Employee> findBySalaryGreaterThan(Double salary);
    List<Employee> findByDepartment_Name(String deptName);

    // Custom JPQL
    @Query("SELECT e FROM Employee e WHERE e.department.name = :dept AND e.salary > :min")
    List<Employee> findWellPaidInDept(@Param("dept") String dept, @Param("min") double min);

    // Native SQL
    @Query(value = "SELECT * FROM employees WHERE salary > :min", nativeQuery = true)
    List<Employee> findAllWithSalaryOverNative(@Param("min") double min);

    // Pagination
    Page<Employee> findByDepartment_Name(String deptName, Pageable pageable);
}
