package com.deepskilling.singleton;

public class SingletonTest {
    public static void main(String[] args) {
        Logger a = Logger.getInstance();
        Logger b = Logger.getInstance();
        Logger c = Logger.getInstance();

        a.log("First message via a");
        b.log("Second message via b");

        System.out.println("a == b : " + (a == b));
        System.out.println("b == c : " + (b == c));
        System.out.println("hashCodes: " + a.hashCode() + " / " + b.hashCode() + " / " + c.hashCode());

        if (a == b && b == c) {
            System.out.println("PASS: Only one Logger instance exists.");
        } else {
            System.out.println("FAIL: Singleton contract broken.");
        }
    }
}
