package com.deepskilling.payment;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);
    private final Random random = new Random();

    // Exercise 4: circuit breaker + retry + fallback
    @GetMapping("/{id}")
    @CircuitBreaker(name = "paymentCB", fallbackMethod = "paymentFallback")
    @Retry(name = "paymentRetry")
    public Map<String, Object> pay(@PathVariable String id) {
        log.info("Attempting to reach slow payment provider for {}", id);
        // Simulate ~50% failure
        if (random.nextBoolean()) {
            throw new RuntimeException("payment provider timed out");
        }
        return Map.of("id", id, "status", "SUCCESS", "amount", 1200);
    }

    public Map<String, Object> paymentFallback(String id, Throwable t) {
        log.warn("Fallback triggered for id={}: {}", id, t.getMessage());
        return Map.of("id", id, "status", "PENDING", "reason", "provider temporarily unavailable, try later");
    }
}
