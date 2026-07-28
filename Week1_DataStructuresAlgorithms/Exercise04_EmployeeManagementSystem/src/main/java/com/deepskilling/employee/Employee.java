package com.deepskilling.employee;
public class Employee {
    private final int employeeId;
    private String name, position;
    private double salary;
    public Employee(int employeeId, String name, String position, double salary) {
        this.employeeId = employeeId; this.name = name; this.position = position; this.salary = salary;
    }
    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getPosition() { return position; }
    public double getSalary() { return salary; }
    public void setName(String n) { this.name = n; }
    public void setPosition(String p) { this.position = p; }
    public void setSalary(double s) { this.salary = s; }
    @Override public String toString() {
        return String.format("Employee{%d, %s, %s, %.2f}", employeeId, name, position, salary);
    }
}
