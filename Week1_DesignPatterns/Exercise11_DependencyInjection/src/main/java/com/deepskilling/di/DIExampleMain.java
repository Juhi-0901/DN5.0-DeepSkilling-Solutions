package com.deepskilling.di;

public class DIExampleMain {
    public static void main(String[] args) {
        CustomerRepository repo = new CustomerRepositoryImpl();
        CustomerService service = new CustomerService(repo);

        System.out.println("Look up C001 -> " + service.findById("C001"));
        System.out.println("Look up C999 -> " + service.findById("C999"));
    }
}
