
package com.smartbank.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountNumberGeneratorTest {

    @Test
    void testAccountNumberFormat() {
        String accountNumber =
                AccountNumberGenerator.generateAccountNumber();

        assertTrue(accountNumber.startsWith("SB"));
    }

    @Test
    void testUniqueAccountNumbers() {
        String first =
                AccountNumberGenerator.generateAccountNumber();

        String second =
                AccountNumberGenerator.generateAccountNumber();

        assertNotEquals(first, second);
    }

    // Test 3: Check account number is not empty
    @Test
    void testAccountNumberNotEmpty() {
        String accountNumber =
                AccountNumberGenerator.generateAccountNumber();

        assertFalse(accountNumber.isEmpty());
    }
}
