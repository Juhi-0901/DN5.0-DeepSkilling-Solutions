package com.deepskilling.singleton;

/**
 * Thread-safe Singleton Logger using the initialization-on-demand holder idiom.
 * Avoids the cost of synchronized while still being lazy and safe.
 */
public class Logger {

    private Logger() {
        // Prevent reflection abuse
        if (Holder.INSTANCE != null) {
            throw new IllegalStateException("Logger already instantiated. Use getInstance().");
        }
        System.out.println("[Logger] Instance created at " + System.currentTimeMillis());
    }

    private static class Holder {
        private static final Logger INSTANCE = new Logger();
    }

    public static Logger getInstance() {
        return Holder.INSTANCE;
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
