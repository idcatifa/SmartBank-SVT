
package com.smartbank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    void testCustomerDetails() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        assertEquals(101, customer.getCustomerId());
        assertEquals("Atifa", customer.getName());
        assertEquals("atifa@gmail.com", customer.getEmail());
        assertTrue(customer.isKycVerified());
    }

    @Test
    void testUpdateCustomerName() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", true);

        customer.setName("Sara");

        assertEquals("Sara", customer.getName());
    }

    @Test
    void testUpdateKYCStatus() {
        Customer customer = new Customer(
                101, "Atifa", "atifa@gmail.com", false);

        customer.setKycVerified(true);

        assertTrue(customer.isKycVerified());
    }
}
