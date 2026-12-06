package com.smartbank.util;

import com.smartbank.model.Account;
import com.smartbank.model.Customer;

import java.util.Collection;

public class BankReports {
    public static class BankAudit {
        public static void listAccounts(Collection<Account> accounts) {
            System.out.println("=== All Accounts ===");
            for (Account acc : accounts) {
                System.out.println(acc);
            }
        }

        public static void listCustomers(Collection<Account> accounts) {
            System.out.println("=== All Customers ===");
            for (Account acc : accounts) {
                Customer c = acc.getCustomer();
                System.out.println(c);
            }
        }
    }
}
