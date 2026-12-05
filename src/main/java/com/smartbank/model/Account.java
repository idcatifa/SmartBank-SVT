package com.smartbank.model;

import com.smartbank.util.AccountNumberGenerator;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
	private String accountNumber;
	private Customer customer;
	protected double balance;
	private List<Transaction> transactions = new ArrayList<>();

	public Account(Customer customer, double initialBalance) {
		this.accountNumber = AccountNumberGenerator.generateAccountNumber();
		this.customer = customer;
		this.balance = initialBalance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public Customer getCustomer() {
		return customer;
	}

	public double getBalance() {
		return balance;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}

	public void deposit(double amount, String mode) {
		balance += amount;
		transactions.add(new Transaction("Deposit (" + mode + ")", amount));
	}

	public abstract void withdraw(double amount);

	public abstract double calculateInterest();

	@Override
	public String toString() {
		return "Account{" + "accountNo='" + accountNumber + '\'' + ", customer=" + customer.getName() + ", balance="
				+ balance + '}';
	}
}
