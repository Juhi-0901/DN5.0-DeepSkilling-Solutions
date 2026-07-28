package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Employee;
import com.cognizant.ormlearn.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    @Transactional(readOnly = true)
    public List<Employee> getAllPermanentEmployees() { return repo.getAllPermanentEmployees(); }

    @Transactional(readOnly = true)
    public List<Employee> withSalaryGreaterThan(double min) { return repo.getEmployeesWithSalaryGreaterThan(min); }

    @Transactional(readOnly = true)
    public Double departmentAverage(String dept) { return repo.averageSalaryOfDepartment(dept); }
}
