package com.deepskilling.employee;

public class EmployeeDemo {
    public static void main(String[] args) {
        EmployeeArray employees = new EmployeeArray(10);
        employees.add(new Employee(1, "Raktim", "Developer", 60000));
        employees.add(new Employee(2, "Juhi",   "Analyst",   50000));
        employees.add(new Employee(3, "Nipun",  "PM",       120000));

        System.out.println("--- traverse ---"); employees.traverse();
        System.out.println("--- search 2 --- " + employees.search(2));
        System.out.println("--- delete 1 --- " + employees.delete(1));
        System.out.println("--- traverse ---"); employees.traverse();
    }
}
