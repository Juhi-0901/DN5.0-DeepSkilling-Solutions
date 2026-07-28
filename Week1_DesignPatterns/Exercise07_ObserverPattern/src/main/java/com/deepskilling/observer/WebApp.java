package com.deepskilling.observer;
public class WebApp implements Observer {
    @Override public void update(String symbol, double price) {
        System.out.println("[WebApp] Price update: " + symbol + " = $" + price);
    }
}
