package com.smartbank.model;

import com.smartbank.exception.InsufficientBalanceException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SavingsAccountAdditionalTest {

    private Customer createCustomer() {
        return new Customer(201, "Nusrat Jahan",
                "nusrat@gmail.com", true);
    }

    @Test
    void testNegativeWithdrawal() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(-500));
    }

    @Test
    void testZeroWithdrawal() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(0));
    }

    @Test
    void testFailedWithdrawalDoesNotChangeBalance() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(4500));

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testFailedWithdrawalDoesNotCreateTransaction() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(4500));

        assertEquals(0, account.getTransactions().size());
    }

    @Test
    void testSuccessfulWithdrawalCreatesTransaction() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        account.withdraw(500);

        assertEquals(1, account.getTransactions().size());

        assertTrue(account.getTransactions()
                .get(0).toString().contains("Withdrawal: 500.0"));
    }

    @Test
    void testInterestAfterWithdrawal() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        account.withdraw(1000);

        assertEquals(160, account.calculateInterest(), 0.001);
    }

    @Test
    void testMultipleWithdrawals() {
        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        account.withdraw(1000);
        account.withdraw(1000);
        account.withdraw(2000);

        assertEquals(1000, account.getBalance());
        assertEquals(3, account.getTransactions().size());
    }
}

