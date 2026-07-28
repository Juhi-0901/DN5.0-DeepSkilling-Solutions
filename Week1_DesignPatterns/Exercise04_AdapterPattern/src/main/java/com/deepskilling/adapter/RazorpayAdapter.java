package com.deepskilling.adapter;

public class RazorpayAdapter implements PaymentProcessor {
    private final RazorpayGateway razorpay;
    public RazorpayAdapter(RazorpayGateway r) { this.razorpay = r; }
    @Override
    public boolean processPayment(String customer, double amount) {
        String id = razorpay.createOrder((long) (amount * 100), customer);
        return id != null;
    }
}
