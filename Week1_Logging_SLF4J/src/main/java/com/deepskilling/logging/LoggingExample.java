package com.deepskilling.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Exercise 1: Basic Error / Warn / Info / Debug levels. */
public class LoggingExample {
    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);

    public static void main(String[] args) {
        logger.trace("This is a TRACE message");
        logger.debug("This is a DEBUG message");
        logger.info ("This is an INFO message");
        logger.warn ("This is a WARN message");
        logger.error("This is an ERROR message");

        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            logger.error("Arithmetic error occurred", e);
        }
    }
}
