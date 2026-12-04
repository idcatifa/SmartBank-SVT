
package com.smartbank.service;

import com.smartbank.exception.InvalidAccountException;
import com.smartbank.model.Account;
import com.smartbank.model.Customer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ServiceBranchCoverageTest {

    @Test
    void testKYCVerifiedCustomer() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                701, "Rahim", "rahim@gmail.com", true);

        assertTrue(service.verifyKYC(customer));
    }

    @Test
    void testKYCUnverifiedCustomer() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                702, "Karim", "karim@gmail.com", false);

        assertFalse(service.verifyKYC(customer));
    }

    @Test
    void testOpenSavingsAccountBranch() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                703, "Mim", "mim@gmail.com", true);

        Account account =
                service.openAccount(customer, "savings", 5000);

        assertNotNull(account);
        assertEquals("savings",
                account.getClass().getSimpleName().replace("Account", "")
                        .toLowerCase());
    }

    @Test
    void testOpenCurrentAccountBranch() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                704, "Nusrat", "nusrat@gmail.com", true);

        Account account =
                service.openAccount(customer, "current", 5000);

        assertNotNull(account);
        assertEquals("CurrentAccount",
                account.getClass().getSimpleName());
    }

    @Test
    void testInvalidAccountTypeBranch() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                705, "Sakib", "sakib@gmail.com", true);

        assertThrows(RuntimeException.class,
                () -> service.openAccount(customer, "fixed", 5000));

        assertEquals(0, service.getAllAccounts().size());
    }

    @Test
    void testLoanEligibleBranch() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                706, "Atifa", "atifa@gmail.com", true);

        assertTrue(service.checkLoanEligibility(customer));
    }

    @Test
    void testLoanNotEligibleBranch() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                707, "Rafi", "rafi@gmail.com", false);

        assertFalse(service.checkLoanEligibility(customer));
    }

    @Test
    void testCloseExistingAccountBranch() {

        SmartBankService service = new SmartBankService();

        Customer customer = new Customer(
                708, "Ayesha", "ayesha@gmail.com", true);

        Account account =
                service.openAccount(customer, "savings", 5000);

        service.closeAccount(account.getAccountNumber());

        assertNull(service.getAccount(account.getAccountNumber()));
    }

    @Test
    void testCloseNonexistentAccountBranch() {

        SmartBankService service = new SmartBankService();

        assertThrows(InvalidAccountException.class,
                () -> service.closeAccount("SB999999"));
    }
}
