package com.deepskilling.adapter;

/** Adaptee 1 - Stripe with its own API. */
public class StripeGateway {
    public boolean makePayment(double amountInCents, String customerToken) {
        System.out.println("[Stripe] Charging " + amountInCents + " cents to token " + customerToken);
        return true;
    }
}
