package com.smartbank.model;

public class Customer {
	private int customerId;
	private String name;
	private String email;
	private boolean kycVerified;

	public Customer(int customerId, String name, String email, boolean kycVerified) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.kycVerified = kycVerified;
	}

	// Getters and Setters
	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isKycVerified() {
		return kycVerified;
	}

	public void setKycVerified(boolean kycVerified) {
		this.kycVerified = kycVerified;
	}

	@Override
	public String toString() {
		return "Customer{" + "ID=" + customerId + ", name='" + name + '\'' + ", email='" + email + '\'' + ", KYC="
				+ kycVerified + '}';
	}
}
