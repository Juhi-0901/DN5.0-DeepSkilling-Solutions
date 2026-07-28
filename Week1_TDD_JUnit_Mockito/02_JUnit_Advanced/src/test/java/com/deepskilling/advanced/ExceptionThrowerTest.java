package com.deepskilling.advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Exercise 4: Exception Testing */
class ExceptionThrowerTest {
    private final ExceptionThrower t = new ExceptionThrower();

    @Test void throwsIllegalArg() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> t.throwException(1));
        assertEquals("bad arg", ex.getMessage());
    }
    @Test void throwsIllegalState() {
        assertThrows(IllegalStateException.class, () -> t.throwException(2));
    }
    @Test void throwsNpe() {
        assertThrows(NullPointerException.class, () -> t.throwException(3));
    }
}
