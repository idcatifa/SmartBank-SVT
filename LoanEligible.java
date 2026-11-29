package com.smartbank.interfaces;

import com.smartbank.model.Customer;

public interface LoanEligible {
    boolean checkLoanEligibility(Customer customer);
}

