package com.deepskilling.adapter;

/** Adaptee 2 - PayPal with a different API shape. */
public class PayPalGateway {
    public boolean sendMoney(String receiverEmail, double amountDollars) {
        System.out.println("[PayPal] Sending $" + amountDollars + " to " + receiverEmail);
        return true;
    }
}
