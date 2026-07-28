package com.deepskilling.adapter;

public class AdapterTest {
    public static void main(String[] args) {
        PaymentProcessor[] processors = {
                new StripeAdapter(new StripeGateway()),
                new PayPalAdapter(new PayPalGateway()),
                new RazorpayAdapter(new RazorpayGateway())
        };
        for (PaymentProcessor p : processors) {
            System.out.println("Result: " + p.processPayment("customer_abc", 99.99));
        }
    }
}
