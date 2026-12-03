
package com.smartbank.service;

import com.smartbank.model.Account;
import com.smartbank.model.Customer;
import com.smartbank.model.SavingsAccount;
import com.smartbank.model.CurrentAccount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTypeEPTest {

    private SmartBankService service;
    private Customer customer;

    @BeforeEach
    void setUp() {
        service = new SmartBankService();

        customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);
    }

    //  equivalence partition
    @ParameterizedTest
    @ValueSource(strings = {"savings", "current"})
    void testValidAccountTypes(String type) {

        Account account =
                service.openAccount(customer, type, 5000);

        assertNotNull(account);

        if (type.equals("savings")) {
            assertTrue(account instanceof SavingsAccount);
        } else {
            assertTrue(account instanceof CurrentAccount);
        }
    }

    // Invalid equivalence partition
    @ParameterizedTest
    @ValueSource(strings = {"fixed", "student", "unknown"})
    void testInvalidAccountTypes(String type) {

        assertThrows(RuntimeException.class, () ->
                service.openAccount(customer, type, 5000));
    }
}
