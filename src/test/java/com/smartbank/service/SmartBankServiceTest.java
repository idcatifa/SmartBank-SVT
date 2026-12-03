
package com.smartbank.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.smartbank.exception.InvalidAccountException;
import com.smartbank.model.*;

public class SmartBankServiceTest {

    private SmartBankService service;
    private Customer verifiedCustomer;
    private Customer unverifiedCustomer;

    @BeforeEach
    void setUp() {

        service = new SmartBankService();

        verifiedCustomer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        unverifiedCustomer = new Customer(
                102, "Sara", "sara@gmail.com", false);
    }

    @Test
    void testOpenSavingsAccount() {

        Account account = service.openAccount(
                verifiedCustomer, "savings", 5000);

        assertNotNull(account);
        assertEquals(5000.0, account.getBalance());
        assertTrue(account instanceof SavingsAccount);
    }

    @Test
    void testOpenCurrentAccount() {

        Account account = service.openAccount(
                verifiedCustomer, "current", 10000);

        assertNotNull(account);
        assertEquals(10000.0, account.getBalance());
        assertTrue(account instanceof CurrentAccount);
    }

    @Test
    void testInvalidAccountType() {

        assertThrows(RuntimeException.class, () ->
                service.openAccount(
                        verifiedCustomer, "fixed", 5000));
    }

    @Test
    void testKYCNotVerified() {

        assertThrows(RuntimeException.class, () ->
                service.openAccount(
                        unverifiedCustomer, "savings", 5000));
    }

    @Test
    void testCloseAccount() {

        Account account = service.openAccount(
                verifiedCustomer, "savings", 5000);

        String accountNumber = account.getAccountNumber();

        service.closeAccount(accountNumber);

        assertNull(service.getAccount(accountNumber));
    }

    @Test
    void testCloseInvalidAccount() {

        assertThrows(InvalidAccountException.class, () ->
                service.closeAccount("INVALID123"));
    }

    @Test
    void testLoanEligibilityForVerifiedCustomer() {

        assertTrue(service.checkLoanEligibility(verifiedCustomer));
    }

    @Test
    void testLoanEligibilityForUnverifiedCustomer() {

        assertFalse(service.checkLoanEligibility(unverifiedCustomer));
    }

    @Test
    void testKYCVerification() {

        assertTrue(service.verifyKYC(verifiedCustomer));
        assertFalse(service.verifyKYC(unverifiedCustomer));
    }
    @Test
    void testGetAccount() {
        Account account = service.openAccount(
                verifiedCustomer, "savings", 5000);

        Account found = service.getAccount(account.getAccountNumber());

        assertNotNull(found);
        assertEquals(account, found);
    }

    @Test
    void testGetAccountNotFound() {

        assertNull(service.getAccount("INVALID123"));
    }

    @Test
    void testGetAllAccounts() {
        service.openAccount(verifiedCustomer, "savings", 5000);

        assertEquals(1, service.getAllAccounts().size());
    }

    @Test
    void testGetAllAccountsEmpty() {
        assertTrue(service.getAllAccounts().isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"savings", "SAVINGS", "Savings"})
    void testOpenSavingsAccountWithDifferentCases(String type) {

        Account account = service.openAccount(
                verifiedCustomer, type, 5000);

        assertNotNull(account);
        assertTrue(account instanceof SavingsAccount);
    }
}
