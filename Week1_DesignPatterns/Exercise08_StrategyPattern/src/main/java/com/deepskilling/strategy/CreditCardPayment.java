package com.deepskilling.strategy;
public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;
    private final String holder;
    public CreditCardPayment(String cardNumber, String holder) { this.cardNumber = cardNumber; this.holder = holder; }
    @Override public void pay(double amount) {
        String masked = "****-****-****-" + cardNumber.substring(cardNumber.length()-4);
        System.out.println("Paid $" + amount + " via card " + masked + " (" + holder + ")");
    }
}
