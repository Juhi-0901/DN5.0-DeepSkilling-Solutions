package com.deepskilling.ems.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/** Exercise 2: Department entity. One Department -> many Employees. */
@Entity
@Table(name = "departments")
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Employee> employees = new ArrayList<>();

    public Department() {}
    public Department(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public List<Employee> getEmployees() { return employees; }
    public void setName(String name) { this.name = name; }
}
