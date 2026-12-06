package com.smartbank.model;

import com.smartbank.exception.InsufficientBalanceException;

public class CurrentAccount extends Account {
	private static final double OVERDRAFT_LIMIT = -5000.0;

	public CurrentAccount(Customer customer, double initialBalance) {
		super(customer, initialBalance);
	}

	@Override
	public void withdraw(double amount) {
		if (balance - amount < OVERDRAFT_LIMIT) {
			throw new InsufficientBalanceException("Withdrawal denied! Overdraft limit exceeded.");
		}
		balance -= amount;
		getTransactions().add(new Transaction("Withdrawal", amount));
	}

	@Override
	public double calculateInterest() {
		return 0; // Current accounts do not earn interest
	}
}
