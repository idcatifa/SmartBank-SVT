
package com.smartbank.model;

import com.smartbank.exception.InsufficientBalanceException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SavingsAccountTest {

    @Test
    void testWithdrawAtMinimumBalance() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        SavingsAccount account =
                new SavingsAccount(customer, 5000);

        account.withdraw(4000);

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testWithdrawBelowMinimumBalance() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        SavingsAccount account =
                new SavingsAccount(customer, 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(4001));
    }

    @Test
    void testWithdrawAboveMinimumBalance() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        SavingsAccount account =
                new SavingsAccount(customer, 5000);

        account.withdraw(3999);

        assertEquals(1001, account.getBalance());
    }

}
