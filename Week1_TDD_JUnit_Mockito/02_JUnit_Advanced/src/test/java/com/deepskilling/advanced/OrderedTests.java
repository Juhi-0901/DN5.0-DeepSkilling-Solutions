package com.deepskilling.advanced;

import org.junit.jupiter.api.*;

/** Exercise 3: Controlling execution order */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OrderedTests {
    @Test @Order(1) void first()  { System.out.println("first");  }
    @Test @Order(2) void second() { System.out.println("second"); }
    @Test @Order(3) void third()  { System.out.println("third");  }
}
