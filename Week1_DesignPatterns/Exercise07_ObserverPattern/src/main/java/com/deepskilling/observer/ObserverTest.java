package com.deepskilling.observer;

public class ObserverTest {
    public static void main(String[] args) {
        StockMarket market = new StockMarket();
        Observer mobile = new MobileApp("raktim");
        Observer web = new WebApp();
        market.registerObserver(mobile);
        market.registerObserver(web);

        System.out.println("--- Set AAPL 190.5 ---");
        market.setPrice("AAPL", 190.5);

        System.out.println("--- Set GOOG 141.2 (mobile de-registered) ---");
        market.deregisterObserver(mobile);
        market.setPrice("GOOG", 141.2);
    }
}
