
package com.smartbank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionTest {

    @Test
    void testTransactionType() {
        Transaction transaction =
                new Transaction("Deposit", 1000);

        assertTrue(transaction.toString().contains("Deposit"));
    }

    @Test
    void testTransactionAmount() {
        Transaction transaction =
                new Transaction("Withdrawal", 500);

        assertTrue(transaction.toString().contains("500.0"));
    }

    @Test
    void testTransactionNotEmpty() {
        Transaction transaction =
                new Transaction("Deposit", 2000);

        assertNotNull(transaction.toString());
        assertFalse(transaction.toString().isEmpty());
    }

    @Test
    void testTransactionTimestamp() {
        Transaction transaction =
                new Transaction("Deposit", 1500);

        assertTrue(transaction.toString().contains("["));
        assertTrue(transaction.toString().contains("]"));
    }
}
