package com.deepskilling.employee;

/** Array-backed employee store. */
public class EmployeeArray {
    private Employee[] employees;
    private int size;
    public EmployeeArray(int capacity) { this.employees = new Employee[capacity]; }

    // O(1) amortized (assuming space)
    public void add(Employee e) {
        if (size == employees.length) throw new IllegalStateException("Array full");
        employees[size++] = e;
    }
    // O(n)
    public Employee search(int id) {
        for (int i = 0; i < size; i++) if (employees[i].getEmployeeId() == id) return employees[i];
        return null;
    }
    // O(n)
    public void traverse() {
        for (int i = 0; i < size; i++) System.out.println(employees[i]);
    }
    // O(n)
    public boolean delete(int id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeId() == id) {
                for (int j = i; j < size - 1; j++) employees[j] = employees[j + 1];
                employees[--size] = null;
                return true;
            }
        }
        return false;
    }
    public int size() { return size; }
}
