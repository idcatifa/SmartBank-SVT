package com.smartbank.service;

import com.smartbank.exception.InvalidAccountException;
import com.smartbank.interfaces.LoanEligible;
import com.smartbank.interfaces.KYCVerification;
import com.smartbank.model.*;

import java.util.*;

public class SmartBankService extends BankService implements LoanEligible, KYCVerification {
    private Map<String, Account> accounts = new HashMap<>();

    @Override
    public Account openAccount(Customer customer, String type, double initialBalance) {
        if (!verifyKYC(customer)) {
            throw new RuntimeException("KYC not verified! Cannot open account.");
        }
        Account acc;
        if ("savings".equalsIgnoreCase(type)) {
            acc = new SavingsAccount(customer, initialBalance);
        } else if ("current".equalsIgnoreCase(type)) {
            acc = new CurrentAccount(customer, initialBalance);
        } else {
            throw new RuntimeException("Invalid account type.");
        }
        accounts.put(acc.getAccountNumber(), acc);
        return acc;
    }

    @Override
    public void closeAccount(String accountNumber) {
        if (!accounts.containsKey(accountNumber)) {
            throw new InvalidAccountException("Account not found: " + accountNumber);
        }
        accounts.remove(accountNumber);
    }

    @Override
    public void processLoan(Customer customer, double amount) {
        if (checkLoanEligibility(customer)) {
            System.out.println("Loan approved for " + customer.getName() + ": " + amount);
        } else {
            System.out.println("Loan denied for " + customer.getName());
        }
    }

    @Override
    public boolean checkLoanEligibility(Customer customer) {
        return customer.isKycVerified();
    }

    @Override
    public boolean verifyKYC(Customer customer) {
        return customer.isKycVerified();
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }
}
