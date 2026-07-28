package com.cognizant.ormlearn.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/** Handson 2: O/R mapping demo (@ManyToOne, @ManyToMany with JoinTable). */
@Entity
@Table(name = "employee")
public class Employee {
    @Id @GeneratedValue @Column(name = "em_id") private Integer id;
    @Column(name = "em_name") private String name;
    @Column(name = "em_date_of_birth") private LocalDate dateOfBirth;
    @Column(name = "em_permanent") private boolean permanent;
    @Column(name = "em_salary") private Double salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "em_dp_id")
    private Department department;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "employee_skill",
            joinColumns = @JoinColumn(name = "es_em_id"),
            inverseJoinColumns = @JoinColumn(name = "es_sk_id"))
    private Set<Skill> skillList = new HashSet<>();

    public Employee() {}
    public Integer getId() { return id; }
    public String getName() { return name; }
    public boolean isPermanent() { return permanent; }
    public Double getSalary() { return salary; }
    public Department getDepartment() { return department; }
    public Set<Skill> getSkillList() { return skillList; }
    public void setName(String n) { this.name = n; }
    public void setDateOfBirth(LocalDate d) { this.dateOfBirth = d; }
    public void setPermanent(boolean b) { this.permanent = b; }
    public void setSalary(Double s) { this.salary = s; }
    public void setDepartment(Department d) { this.department = d; }
    public void setSkillList(Set<Skill> sk) { this.skillList = sk; }
}
