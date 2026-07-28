package com.cognizant.springlearn.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public class Employee {

    private Integer id;

    @NotBlank(message = "name is required")
    @Size(min = 3, max = 50)
    private String name;

    @NotNull(message = "salary required")
    @Min(0)
    private Double salary;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull
    private LocalDate dateOfBirth;

    private boolean permanent;
    private List<String> skills;

    public Employee() {}
    public Employee(Integer id, String name, Double salary, LocalDate dob, boolean permanent, List<String> skills) {
        this.id = id; this.name = name; this.salary = salary; this.dateOfBirth = dob; this.permanent = permanent; this.skills = skills;
    }
    public Integer getId() { return id; } public void setId(Integer id) { this.id = id; }
    public String getName() { return name; } public void setName(String s) { this.name = s; }
    public Double getSalary() { return salary; } public void setSalary(Double d) { this.salary = d; }
    public LocalDate getDateOfBirth() { return dateOfBirth; } public void setDateOfBirth(LocalDate d) { this.dateOfBirth = d; }
    public boolean isPermanent() { return permanent; } public void setPermanent(boolean b) { this.permanent = b; }
    public List<String> getSkills() { return skills; } public void setSkills(List<String> s) { this.skills = s; }
}
