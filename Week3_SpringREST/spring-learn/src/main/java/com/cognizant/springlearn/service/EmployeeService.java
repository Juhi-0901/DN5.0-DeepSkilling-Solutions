package com.cognizant.springlearn.service;

import com.cognizant.springlearn.dao.EmployeeDao;
import com.cognizant.springlearn.model.Employee;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeDao dao;
    public EmployeeService(EmployeeDao dao) { this.dao = dao; }
    @Transactional public List<Employee> getAllEmployees() { return dao.getAllEmployees(); }
    public Employee getById(Integer id) { return dao.getById(id); }
    public Employee add(Employee e) { return dao.add(e); }
    public Employee update(Integer id, Employee e) { return dao.update(id, e); }
    public void delete(Integer id) { dao.delete(id); }
}
