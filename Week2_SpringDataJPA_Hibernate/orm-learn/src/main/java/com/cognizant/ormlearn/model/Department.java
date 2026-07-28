package com.cognizant.ormlearn.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "department")
public class Department {
    @Id @GeneratedValue @Column(name = "dp_id") private Integer id;
    @Column(name = "dp_name") private String name;

    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
    private List<Employee> employees = new ArrayList<>();

    public Department() {}
    public Department(String name) { this.name = name; }
    public Integer getId() { return id; }
    public String getName() { return name; }
    public List<Employee> getEmployees() { return employees; }
}
