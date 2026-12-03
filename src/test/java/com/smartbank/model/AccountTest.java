
package com.smartbank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    void testDeposit() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        SavingsAccount account =
                new SavingsAccount(customer, 5000);

        account.deposit(1000, "Cash");

        assertEquals(6000, account.getBalance());
    }

    @Test
    void testDepositCreatesTransaction() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        SavingsAccount account =
                new SavingsAccount(customer, 5000);

        account.deposit(1000, "Cash");

        assertEquals(1, account.getTransactions().size());
    }

    @Test
    void testMultipleDeposits() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        SavingsAccount account =
                new SavingsAccount(customer, 5000);

        account.deposit(1000, "Cash");
        account.deposit(2000, "Online");

        assertEquals(8000, account.getBalance());
        assertEquals(2, account.getTransactions().size());
    }
}
