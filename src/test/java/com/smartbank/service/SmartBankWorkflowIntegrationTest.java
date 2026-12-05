
package com.smartbank.service;

import com.smartbank.exception.InsufficientBalanceException;
import com.smartbank.model.Account;
import com.smartbank.model.Customer;
import com.smartbank.model.CurrentAccount;
import com.smartbank.model.SavingsAccount;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmartBankWorkflowIntegrationTest {

    @Test
    void testCompleteSavingsAccountWorkflow() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                301, "Nusrat Jahan",
                "nusrat@gmail.com", true);

        Account account =
                service.openAccount(customer, "savings", 5000);

        assertNotNull(account);
        assertSame(account,
                service.getAccount(account.getAccountNumber()));

        account.deposit(1000, "Cash");
        account.withdraw(2000);

        assertEquals(4000, account.getBalance());
        assertEquals(160, account.calculateInterest(), 0.001);
        assertEquals(2, account.getTransactions().size());

        assertEquals(1, service.getAllAccounts().size());
    }

    @Test
    void testCurrentAccountWorkflow() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                302, "Sakib Ahmed",
                "sakib@gmail.com", true);

        Account account =
                service.openAccount(customer, "current", 1000);

        assertTrue(account instanceof CurrentAccount);

        account.withdraw(3000);

        assertEquals(-2000, account.getBalance());
        assertEquals(0, account.calculateInterest());
        assertEquals(1, account.getTransactions().size());
    }

    @Test
    void testUnverifiedCustomerCannotOpenAccount() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                303, "Rahim",
                "rahim@gmail.com", false);

        assertThrows(RuntimeException.class,
                () -> service.openAccount(
                        customer, "savings", 5000));

        assertEquals(0, service.getAllAccounts().size());
    }

    @Test
    void testClosedAccountCannotBeRetrieved() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                304, "Karim",
                "karim@gmail.com", true);

        Account account =
                service.openAccount(customer, "savings", 5000);

        String accountNumber = account.getAccountNumber();

        service.closeAccount(accountNumber);

        assertNull(service.getAccount(accountNumber));
        assertEquals(0, service.getAllAccounts().size());
    }

    @Test
    void testWithdrawalBeyondLimitDoesNotChangeAccountBalance() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                305, "Mim",
                "mim@gmail.com", true);

        Account account =
                service.openAccount(customer, "savings", 5000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(4500));

        assertEquals(5000, account.getBalance());
        assertEquals(0, account.getTransactions().size());
    }
}
