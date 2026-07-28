package com.deepskilling.strategy;
public class UpiPayment implements PaymentStrategy {
    private final String vpa;
    public UpiPayment(String vpa) { this.vpa = vpa; }
    @Override public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " via UPI (" + vpa + ")");
    }
}
