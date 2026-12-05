package com.smartbank.model;

import com.smartbank.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {
	private static final double MIN_BALANCE = 1000.0;

	public SavingsAccount(Customer customer, double initialBalance) {
		super(customer, initialBalance);
	}

	@Override
	public void withdraw(double amount) {
		if (balance - amount < MIN_BALANCE) {
			throw new InsufficientBalanceException("Withdrawal denied! Minimum balance required: " + MIN_BALANCE);
		}
		balance -= amount;
		getTransactions().add(new Transaction("Withdrawal", amount));
	}

	@Override
	public double calculateInterest() {
		return balance * 0.04; // 4% interest
	}
}
