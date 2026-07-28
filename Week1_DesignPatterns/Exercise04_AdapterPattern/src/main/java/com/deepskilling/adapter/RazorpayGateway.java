package com.deepskilling.adapter;

/** Adaptee 3 - Razorpay with yet another API. */
public class RazorpayGateway {
    public String createOrder(long amountPaise, String buyerId) {
        System.out.println("[Razorpay] Order created amount=" + amountPaise + " paise, buyer=" + buyerId);
        return "order_" + System.currentTimeMillis();
    }
}
