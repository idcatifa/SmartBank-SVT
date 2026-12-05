package com.smartbank.app;

import com.smartbank.model.*;
import com.smartbank.service.SmartBankService;
import com.smartbank.util.BankReports;

import java.util.Scanner;

public class ConsoleApp {
	public static void main(String[] args) {
		SmartBankService service = new SmartBankService();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n===== SmartBank Console =====");
			System.out.println("1. Register Customer & Open Account");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Loan Service");
			System.out.println("5. Reports");
			System.out.println("0. Exit");
			System.out.print("Select option: ");
			int choice = sc.nextInt();

			try {
				switch (choice) {
				case 1 : {
					System.out.print("Enter Customer ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter Name: ");
					String name = sc.nextLine();
					System.out.print("Enter Email: ");
					String email = sc.nextLine();
					System.out.print("KYC Verified? (true/false): ");
					boolean kyc = sc.nextBoolean();
					Customer cust = new Customer(id, name, email, kyc);

					System.out.print("Enter Account Type (savings/current): ");
					String type = sc.next();
					System.out.print("Enter Initial Balance: ");
					double bal = sc.nextDouble();
					Account acc = service.openAccount(cust, type, bal);
					System.out.println("Account Opened: " + acc);
				}
				case 2 : {
					System.out.print("Enter Account No: ");
					String accNo = sc.next();
					System.out.print("Enter Amount: ");
					double amt = sc.nextDouble();
					service.getAccount(accNo).deposit(amt, "cash");
					System.out.println("Deposited successfully!");
				}
				case 3 : {
					System.out.print("Enter Account No: ");
					String accNo = sc.next();
					System.out.print("Enter Amount: ");
					double amt = sc.nextDouble();
					service.getAccount(accNo).withdraw(amt);
					System.out.println("Withdraw successful!");
				}
				case 4 : {
					System.out.print("Enter Account No: ");
					String accNo = sc.next();
					Account acc = service.getAccount(accNo);
					service.processLoan(acc.getCustomer(), 50000);
				}
				case 5 : BankReports.BankAudit.listAccounts(service.getAllAccounts());
				case 0 : {
					System.out.println("Thank you for using SmartBank!");
					System.exit(0);
				}
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
}
