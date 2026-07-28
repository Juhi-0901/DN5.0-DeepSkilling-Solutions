package com.deepskilling.basic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Exercise 2: Writing Basic JUnit Tests */
class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test void adds() { assertEquals(9, calc.add(4, 5)); }
    @Test void subtracts() { assertEquals(1, calc.subtract(3, 2)); }
    @Test void multiplies() { assertEquals(12, calc.multiply(3, 4)); }
    @Test void divides() { assertEquals(3, calc.divide(9, 3)); }
    @Test void throwsOnDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(9, 0));
    }
}
