package com.deepskilling.di;

import java.util.HashMap;
import java.util.Map;

public class CustomerRepositoryImpl implements CustomerRepository {
    private final Map<String, Customer> db = new HashMap<>();
    public CustomerRepositoryImpl() {
        db.put("C001", new Customer("C001", "Raktim",  "raktim@example.com"));
        db.put("C002", new Customer("C002", "Juhi",    "juhi@example.com"));
        db.put("C003", new Customer("C003", "Nipun",   "nipun@example.com"));
    }
    @Override public Customer findCustomerById(String id) { return db.get(id); }
}
