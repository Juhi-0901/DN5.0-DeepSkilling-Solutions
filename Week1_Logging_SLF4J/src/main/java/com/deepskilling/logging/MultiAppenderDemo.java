package com.deepskilling.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Exercise 3: Uses logback.xml which defines console AND file appenders. */
public class MultiAppenderDemo {
    private static final Logger logger = LoggerFactory.getLogger(MultiAppenderDemo.class);
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) logger.info("Message #{} written to console + app.log", i);
        logger.warn("A warning that goes to both appenders");
    }
}
