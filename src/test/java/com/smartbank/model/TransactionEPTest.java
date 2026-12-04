
package com.smartbank.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionEPTest {

    @ParameterizedTest
    @CsvSource({
            "100, 5100",
            "500, 5500",
            "1000, 6000"
    })
    void testValidDepositAmounts(double amount, double expectedBalance) {

        SavingsAccount account = new SavingsAccount(
                new Customer(501, "Rahim", "rahim@gmail.com", true),
                5000);

        account.deposit(amount, "Cash");

        assertEquals(expectedBalance, account.getBalance(), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "0, 5000",
            "-100, 4900",
            "-500, 4500"
    })
    void testZeroAndNegativeDepositAmounts(
            double amount, double expectedBalance) {

        SavingsAccount account = new SavingsAccount(
                new Customer(502, "Karim", "karim@gmail.com", true),
                5000);

        account.deposit(amount, "Cash");

        assertEquals(expectedBalance, account.getBalance(), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "1000, 4000",
            "2000, 3000"
    })
    void testValidWithdrawalAmounts(
            double amount, double expectedBalance) {

        SavingsAccount account = new SavingsAccount(
                new Customer(503, "Mim", "mim@gmail.com", true),
                5000);

        account.withdraw(amount);

        assertEquals(expectedBalance, account.getBalance(), 0.001);
    }
}
