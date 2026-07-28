package com.deepskilling.strategy;

public class StrategyTest {
    public static void main(String[] args) {
        PaymentContext cart = new PaymentContext();

        cart.setStrategy(new CreditCardPayment("4111111111111234", "Raktim"));
        cart.checkout(499.00);

        cart.setStrategy(new PayPalPayment("raktim@example.com"));
        cart.checkout(199.00);

        cart.setStrategy(new UpiPayment("raktim@okhdfc"));
        cart.checkout(1249.50);
    }
}
