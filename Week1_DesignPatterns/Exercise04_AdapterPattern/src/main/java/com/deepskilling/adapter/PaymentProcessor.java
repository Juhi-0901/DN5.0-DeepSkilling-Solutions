package com.deepskilling.adapter;

/** Target interface expected by the application. */
public interface PaymentProcessor {
    boolean processPayment(String customer, double amount);
}
