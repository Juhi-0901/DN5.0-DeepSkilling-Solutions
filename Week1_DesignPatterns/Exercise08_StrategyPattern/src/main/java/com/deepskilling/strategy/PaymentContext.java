package com.deepskilling.strategy;
public class PaymentContext {
    private PaymentStrategy strategy;
    public void setStrategy(PaymentStrategy strategy) { this.strategy = strategy; }
    public void checkout(double amount) {
        if (strategy == null) throw new IllegalStateException("Choose a payment strategy first");
        strategy.pay(amount);
    }
}
