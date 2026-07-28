package com.deepskilling.ems.model;

import jakarta.persistence.*;

/** Exercise 2: Employee entity - fields + ManyToOne Department. */
@Entity
@Table(name = "employees")
@NamedQuery(name = "Employee.findByEmailDomain",
        query = "SELECT e FROM Employee e WHERE e.email LIKE CONCAT('%', :domain)")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private Double salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    public Employee() {}
    public Employee(String name, String email, Double salary, Department dept) {
        this.name = name; this.email = email; this.salary = salary; this.department = dept;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Double getSalary() { return salary; }
    public Department getDepartment() { return department; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setSalary(Double salary) { this.salary = salary; }
    public void setDepartment(Department d) { this.department = d; }
}
