package com.deepskilling.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Exercise 2: Parameterized logging.
 *
 * Advantages:
 *   - avoids string concatenation cost when the log level is disabled
 *   - readable
 */
public class ParameterizedLogging {
    private static final Logger logger = LoggerFactory.getLogger(ParameterizedLogging.class);

    public static void main(String[] args) {
        String user = "Raktim";
        int loginAttempt = 3;
        long ms = 245;

        logger.info("User {} logged in on attempt {}", user, loginAttempt);
        logger.warn("Request took {} ms - user={}, attempt={}", ms, user, loginAttempt);
        logger.error("Failed login for user {} after {} attempts", user, loginAttempt);

        // With more than 3 params, use Object[]:
        logger.debug("Report generated for {} at {} covering {} rows and size {} bytes",
                new Object[]{ user, java.time.Instant.now(), 1500, 82_444 });
    }
}
