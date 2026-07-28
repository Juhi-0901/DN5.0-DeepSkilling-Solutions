package com.deepskilling.observer;
public class MobileApp implements Observer {
    private final String user;
    public MobileApp(String user) { this.user = user; }
    @Override public void update(String symbol, double price) {
        System.out.println("[MobileApp/" + user + "] " + symbol + " -> $" + price);
    }
}
