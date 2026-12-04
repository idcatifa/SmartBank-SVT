
package com.smartbank.service;

import com.smartbank.model.Account;
import com.smartbank.model.Customer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SmartBankServiceMockitoTest {

    @Mock
    private Customer customer;

    private SmartBankService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new SmartBankService();
    }

    @Test
    void testOpenAccountWithVerifiedCustomer() {

        when(customer.isKycVerified()).thenReturn(true);

        Account account =
                service.openAccount(customer, "savings", 5000);

        assertNotNull(account);
        assertEquals(5000, account.getBalance());

        verify(customer, times(1)).isKycVerified();
    }

    @Test
    void testOpenAccountWithUnverifiedCustomer() {

        when(customer.isKycVerified()).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> service.openAccount(customer, "savings", 5000));

        verify(customer).isKycVerified();
        assertEquals(0, service.getAllAccounts().size());
    }

    @Test
    void testLoanEligibilityWithVerifiedCustomer() {

        when(customer.isKycVerified()).thenReturn(true);

        assertTrue(service.checkLoanEligibility(customer));

        verify(customer).isKycVerified();
    }

    @Test
    void testLoanEligibilityWithUnverifiedCustomer() {

        when(customer.isKycVerified()).thenReturn(false);

        assertFalse(service.checkLoanEligibility(customer));

        verify(customer).isKycVerified();
    }

    @Test
    void testOpenAccountWithInvalidType() {

        when(customer.isKycVerified()).thenReturn(true);

        assertThrows(RuntimeException.class,
                () -> service.openAccount(customer, "fixed", 5000));

        verify(customer).isKycVerified();
        assertEquals(0, service.getAllAccounts().size());
    }
}
