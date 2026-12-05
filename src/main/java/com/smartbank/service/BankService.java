package com.smartbank.service;

import com.smartbank.model.Account;
import com.smartbank.model.Customer;

public abstract class BankService {
    public abstract Account openAccount(Customer customer, String type, double initialBalance);
    public abstract void closeAccount(String accountNumber);
    public abstract void processLoan(Customer customer, double amount);
}
