
package com.smartbank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionHistoryTest {

    private Customer createCustomer() {
        return new Customer(
                401, "Nusrat Jahan",
                "nusrat@gmail.com", true);
    }

    @Test
    void testRetrieveTransactionHistory() {

        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        account.deposit(1000, "Cash");
        account.withdraw(500);

        assertEquals(2, account.getTransactions().size());
    }

    @Test
    void testEmptyTransactionHistory() {

        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        assertTrue(account.getTransactions().isEmpty());
    }

    @Test
    void testMultipleTransactions() {

        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        account.deposit(1000, "Cash");
        account.deposit(500, "Bank");
        account.withdraw(500);

        assertEquals(3, account.getTransactions().size());
    }

    @Test
    void testTransactionOrder() {

        SavingsAccount account =
                new SavingsAccount(createCustomer(), 5000);

        account.deposit(1000, "Cash");
        account.withdraw(500);

        assertTrue(account.getTransactions()
                .get(0).toString().contains("Deposit (Cash)"));

        assertTrue(account.getTransactions()
                .get(1).toString().contains("Withdrawal"));
    }
}
