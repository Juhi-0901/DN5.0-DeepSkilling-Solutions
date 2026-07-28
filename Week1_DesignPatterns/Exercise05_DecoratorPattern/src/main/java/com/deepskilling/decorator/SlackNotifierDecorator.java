package com.deepskilling.decorator;
public class SlackNotifierDecorator extends NotifierDecorator {
    private final String channel;
    public SlackNotifierDecorator(Notifier wrappee, String channel) { super(wrappee); this.channel = channel; }
    @Override public void send(String message) {
        super.send(message);
        System.out.println("[Slack -> #" + channel + "] " + message);
    }
}
