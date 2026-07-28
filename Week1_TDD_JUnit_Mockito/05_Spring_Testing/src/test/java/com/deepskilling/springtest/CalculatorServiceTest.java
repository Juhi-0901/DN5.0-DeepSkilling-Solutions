package com.deepskilling.springtest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Exercise 1: Basic unit test for a Service method. */
class CalculatorServiceTest {
    @Test
    void addsTwoNumbers() {
        assertEquals(7, new CalculatorService().add(3, 4));
    }
}
