package com.deepskilling.advanced;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/** Exercise 1: Parameterized Tests */
class EvenCheckerTest {
    private final EvenChecker checker = new EvenChecker();

    @ParameterizedTest
    @ValueSource(ints = {0, 2, 4, 10, 100, -6})
    void detectsEven(int n) { assertTrue(checker.isEven(n)); }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 11, 99, -7})
    void detectsOdd(int n)  { assertFalse(checker.isEven(n)); }

    @ParameterizedTest(name = "isEven({0}) == {1}")
    @CsvSource({"0,true", "1,false", "2,true", "17,false", "20,true"})
    void csvCases(int n, boolean expected) {
        if (expected) assertTrue(checker.isEven(n));
        else          assertFalse(checker.isEven(n));
    }
}
