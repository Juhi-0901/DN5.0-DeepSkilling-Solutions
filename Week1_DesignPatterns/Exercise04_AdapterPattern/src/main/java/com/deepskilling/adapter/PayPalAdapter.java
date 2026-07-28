package com.deepskilling.adapter;

public class PayPalAdapter implements PaymentProcessor {
    private final PayPalGateway paypal;
    public PayPalAdapter(PayPalGateway paypal) { this.paypal = paypal; }
    @Override
    public boolean processPayment(String customer, double amount) {
        return paypal.sendMoney(customer, amount);
    }
}
