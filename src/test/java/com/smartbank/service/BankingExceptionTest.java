
package com.smartbank.service;

import com.smartbank.exception.InsufficientBalanceException;
import com.smartbank.exception.InvalidAccountException;
import com.smartbank.model.Account;
import com.smartbank.model.Customer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankingExceptionTest {

    private Customer createCustomer() {
        return new Customer(
                601, "Rahim",
                "rahim@gmail.com", true);
    }

    @Test
    void testCloseNonexistentAccount() {

        SmartBankService service = new SmartBankService();

        assertThrows(InvalidAccountException.class,
                () -> service.closeAccount("SB999999"));
    }

    @Test
    void testRetrieveNonexistentAccount() {

        SmartBankService service = new SmartBankService();

        assertNull(service.getAccount("SB999999"));
    }

    @Test
    void testWithdrawalWithInsufficientBalance() {

        SmartBankService service = new SmartBankService();

        Account account =
                service.openAccount(createCustomer(), "savings", 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(4500));

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testWithdrawalBeyondCurrentAccountLimit() {

        SmartBankService service = new SmartBankService();

        Account account =
                service.openAccount(createCustomer(), "current", 1000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(6001));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testOpenAccountWithUnverifiedCustomer() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                602, "Karim",
                "karim@gmail.com", false);

        assertThrows(RuntimeException.class,
                () -> service.openAccount(customer, "savings", 5000));

        assertEquals(0, service.getAllAccounts().size());
    }

    @Test
    void testOpenAccountWithInvalidType() {

        SmartBankService service = new SmartBankService();

        assertThrows(RuntimeException.class,
                () -> service.openAccount(
                        createCustomer(), "fixed", 5000));

        assertEquals(0, service.getAllAccounts().size());
    }
}
