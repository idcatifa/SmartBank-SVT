package com.smartbank.app;

import com.smartbank.model.*;
import com.smartbank.service.SmartBankService;
import com.smartbank.util.BankReports;

public class TestRunner {
    public static void main(String[] args) {
        SmartBankService service = new SmartBankService();

        // Test Case 1: Customer + Savings Account
        Customer c1 = new Customer(1, "Alice", "alice@mail.com", true);
        Account a1 = service.openAccount(c1, "savings", 5000);

        // Test Case 2: Deposit
        a1.deposit(2000, "online");

        // Test Case 3: Withdraw
        a1.withdraw(1000);

        // Test Case 4: Loan Eligibility
        service.processLoan(c1, 20000);

        // Test Case 5: Reports
        BankReports.BankAudit.listAccounts(service.getAllAccounts());
        BankReports.BankAudit.listCustomers(service.getAllAccounts());
    }
}
