package com.deepskilling.basic;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/** Exercise 4: AAA pattern, @BeforeEach / @AfterEach fixtures. */
class BankAccountTest {

    private BankAccount account;

    @BeforeAll static void beforeAll() { System.out.println("suite starting"); }
    @AfterAll  static void afterAll()  { System.out.println("suite done"); }

    @BeforeEach void setUp()    { account = new BankAccount(1000.0); }
    @AfterEach  void tearDown() { account = null; }

    @Test
    void depositIncreasesBalance() {
        // Arrange (done in setUp)
        // Act
        account.deposit(250);
        // Assert
        assertEquals(1250.0, account.getBalance());
    }

    @Test
    void withdrawDecreasesBalance() {
        account.withdraw(400);
        assertEquals(600.0, account.getBalance());
    }

    @Test
    void withdrawTooMuchThrows() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(10_000));
    }
}
