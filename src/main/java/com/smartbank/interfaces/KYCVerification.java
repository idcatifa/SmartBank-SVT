package com.smartbank.interfaces;

import com.smartbank.model.Customer;

public interface KYCVerification {
    boolean verifyKYC(Customer customer);
}
