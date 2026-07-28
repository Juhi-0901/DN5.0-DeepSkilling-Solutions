package com.deepskilling.decorator;
public class EmailNotifier implements Notifier {
    private final String toAddress;
    public EmailNotifier(String toAddress) { this.toAddress = toAddress; }
    @Override public void send(String message) {
        System.out.println("[Email -> " + toAddress + "] " + message);
    }
}
