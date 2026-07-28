package com.deepskilling.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StockMarket implements Stock {
    private final List<Observer> observers = new ArrayList<>();
    private final Map<String, Double> prices = new HashMap<>();

    @Override public void registerObserver(Observer o) { observers.add(o); }
    @Override public void deregisterObserver(Observer o) { observers.remove(o); }
    @Override public void notifyObservers() {
        for (Map.Entry<String, Double> e : prices.entrySet()) {
            for (Observer o : observers) o.update(e.getKey(), e.getValue());
        }
    }

    public void setPrice(String symbol, double price) {
        prices.put(symbol, price);
        notifyObservers();
    }
}
