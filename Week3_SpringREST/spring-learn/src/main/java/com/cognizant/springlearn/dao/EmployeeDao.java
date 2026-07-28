package com.cognizant.springlearn.dao;

import com.cognizant.springlearn.model.Employee;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class EmployeeDao {
    private static final List<Employee> EMPLOYEE_LIST = new ArrayList<>();
    private static final AtomicInteger ID = new AtomicInteger(0);

    public EmployeeDao() {
        add(new Employee(null, "Raktim", 60000.0, LocalDate.of(2001, 5, 12), true,  Arrays.asList("Java","Spring")));
        add(new Employee(null, "Juhi",   55000.0, LocalDate.of(2002, 8, 4),  true,  Arrays.asList("Python","ML")));
        add(new Employee(null, "Nipun",  90000.0, LocalDate.of(1998, 3, 22), false, Arrays.asList("PM","Agile")));
    }

    public List<Employee> getAllEmployees() { return EMPLOYEE_LIST; }
    public Employee getById(Integer id) {
        return EMPLOYEE_LIST.stream().filter(e -> id.equals(e.getId())).findFirst().orElse(null);
    }
    public Employee add(Employee e) {
        e.setId(ID.incrementAndGet());
        EMPLOYEE_LIST.add(e);
        return e;
    }
    public Employee update(Integer id, Employee upd) {
        Employee existing = getById(id);
        if (existing == null) return null;
        existing.setName(upd.getName());
        existing.setSalary(upd.getSalary());
        existing.setDateOfBirth(upd.getDateOfBirth());
        existing.setPermanent(upd.isPermanent());
        existing.setSkills(upd.getSkills());
        return existing;
    }
    public boolean delete(Integer id) {
        return EMPLOYEE_LIST.removeIf(e -> id.equals(e.getId()));
    }
}
