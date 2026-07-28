package com.deepskilling.adapter;

public class StripeAdapter implements PaymentProcessor {
    private final StripeGateway stripe;
    public StripeAdapter(StripeGateway stripe) { this.stripe = stripe; }
    @Override
    public boolean processPayment(String customer, double amount) {
        return stripe.makePayment(amount * 100, customer); // convert dollars -> cents
    }
}
