package com.deepskilling.decorator;

public class DecoratorTest {
    public static void main(String[] args) {
        Notifier basic = new EmailNotifier("user@example.com");
        Notifier withSms = new SMSNotifierDecorator(basic, "+91-98765-43210");
        Notifier full = new SlackNotifierDecorator(withSms, "alerts");

        System.out.println("--- Email only ---");
        basic.send("Hello");

        System.out.println("--- Email + SMS ---");
        withSms.send("Payment received");

        System.out.println("--- Email + SMS + Slack ---");
        full.send("Server DOWN");
    }
}
