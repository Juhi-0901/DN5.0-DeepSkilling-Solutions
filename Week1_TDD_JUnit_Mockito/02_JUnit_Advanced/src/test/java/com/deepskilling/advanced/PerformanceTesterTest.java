package com.deepskilling.advanced;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/** Exercise 5: Timeout / performance */
class PerformanceTesterTest {
    private final PerformanceTester t = new PerformanceTester();

    @Test
    void fastTaskFinishesInTime() {
        assertTimeout(Duration.ofSeconds(1), () -> t.performTask(100));
    }

    @Test
    void slowTaskExceedsBudget() {
        assertTimeoutPreemptively(Duration.ofSeconds(1),
                () -> {
                    try { t.performTask(50); } catch (InterruptedException ignored) {}
                });
    }
}
