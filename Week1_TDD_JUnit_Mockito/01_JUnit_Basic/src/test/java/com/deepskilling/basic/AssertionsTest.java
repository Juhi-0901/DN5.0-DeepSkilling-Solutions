package com.deepskilling.basic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Exercise 3: Assertions in JUnit */
class AssertionsTest {

    @Test
    void testAllCoreAssertions() {
        assertEquals(5, 2 + 3, "equals");
        assertTrue(5 > 3, "true");
        assertFalse(5 < 3, "false");
        assertNull(null, "null");
        assertNotNull(new Object(), "not null");
        assertArrayEquals(new int[]{1,2,3}, new int[]{1,2,3});
        assertThrows(ArithmeticException.class, () -> { int x = 1 / 0; });
        assertAll("group",
                () -> assertEquals(4, 2 * 2),
                () -> assertNotEquals(5, 2 * 2)
        );
    }
}
