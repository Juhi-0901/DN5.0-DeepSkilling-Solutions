package com.deepskilling.ems.service;

import com.deepskilling.ems.model.Employee;
import com.deepskilling.ems.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public List<Employee> findAll() { return repo.findAll(); }
    public Employee findById(Long id) { return repo.findById(id).orElse(null); }
    @Transactional
    public Employee save(Employee e) { return repo.save(e); }
    @Transactional
    public void delete(Long id) { repo.deleteById(id); }
    public List<Employee> search(String q) { return repo.findByNameContainingIgnoreCase(q); }
    public Page<Employee> pageByDepartment(String dept, int page, int size, String sortBy) {
        return repo.findByDepartment_Name(dept, PageRequest.of(page, size, Sort.by(sortBy)));
    }
}
