
package com.smartbank.model;

import com.smartbank.exception.InsufficientBalanceException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CurrentAccountAdditionalTest {

    private Customer createCustomer() {
        return new Customer(202, "Sakib Ahmed",
                "sakib@gmail.com", true);
    }

    @Test
    void testNegativeWithdrawal() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(-500));
    }

    @Test
    void testZeroWithdrawal() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(0));
    }

    @Test
    void testFailedWithdrawalDoesNotChangeBalance() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(10001));

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testFailedWithdrawalDoesNotCreateTransaction() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(10001));

        assertEquals(0, account.getTransactions().size());
    }

    @Test
    void testSuccessfulWithdrawalCreatesTransaction() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        account.withdraw(1000);

        assertEquals(1, account.getTransactions().size());

        assertTrue(account.getTransactions()
                .get(0).toString().contains("Withdrawal: 1000.0"));
    }

    @Test
    void testMultipleWithdrawals() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        account.withdraw(5000);
        account.withdraw(5000);
        account.withdraw(5000);

        assertEquals(-5000, account.getBalance());
        assertEquals(3, account.getTransactions().size());
    }

    @Test
    void testInterestRemainsZeroAfterWithdrawal() {
        CurrentAccount account =
                new CurrentAccount(createCustomer(), 5000);

        account.withdraw(1000);

        assertEquals(0, account.calculateInterest());
    }
}
