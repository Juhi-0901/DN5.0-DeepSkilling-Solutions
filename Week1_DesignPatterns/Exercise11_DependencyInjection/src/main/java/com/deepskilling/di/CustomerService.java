package com.deepskilling.di;
public class CustomerService {
    private final CustomerRepository repository; // constructor-injected

    public CustomerService(CustomerRepository repository) {
        if (repository == null) throw new IllegalArgumentException("repository is required");
        this.repository = repository;
    }
    public Customer findById(String id) { return repository.findCustomerById(id); }
}
