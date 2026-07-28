package com.deepskilling.di;
public class Customer {
    private final String id, name, email;
    public Customer(String id, String name, String email) { this.id = id; this.name = name; this.email = email; }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    @Override public String toString() { return "Customer{" + id + ", " + name + ", " + email + "}"; }
}
