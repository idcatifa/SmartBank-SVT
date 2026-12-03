
package com.smartbank.model;

import com.smartbank.exception.InsufficientBalanceException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CurrentAccountTest {

    @Test
    void testWithdrawAtOverdraftLimit() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        CurrentAccount account =
                new CurrentAccount(customer, 5000);

        account.withdraw(10000);

        assertEquals(-5000, account.getBalance());
    }

    @Test
    void testWithdrawBeyondOverdraftLimit() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        CurrentAccount account =
                new CurrentAccount(customer, 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(10001));
    }

    @Test
    void testCurrentAccountInterest() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        CurrentAccount account =
                new CurrentAccount(customer, 5000);

        assertEquals(0, account.calculateInterest());
    }

    @Test
    void testWithdrawAboveOverdraftLimit() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        CurrentAccount account =
                new CurrentAccount(customer, 5000);

        account.withdraw(9999);

        assertEquals(-4999, account.getBalance());
    }

}
