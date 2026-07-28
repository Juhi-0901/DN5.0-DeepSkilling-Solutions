package com.deepskilling.decorator;
public class SMSNotifierDecorator extends NotifierDecorator {
    private final String phone;
    public SMSNotifierDecorator(Notifier wrappee, String phone) { super(wrappee); this.phone = phone; }
    @Override public void send(String message) {
        super.send(message);
        System.out.println("[SMS -> " + phone + "] " + message);
    }
}
