package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Account {
	private long accId;
	private int customerId;
	private String accountType;
	private BigDecimal balance;
	private LocalDate createdDate;
	
	public Account() {}
	
	public Account(long accId, int custId, String accType, BigDecimal bal) {
		this.accId = accId;
		this.customerId = custId;
		this.accountType = accType;
		this.balance = bal;
		this.createdDate = LocalDate.now();
	}

	@Override
	public String toString() {
		return "Account ID: " + accId + " | Customer ID: " + customerId + " | Account Type: " + accountType + " | Balance: " + balance + " | Created Date: " + createdDate;
	}

	// getters / setters
	public long getAccId() {
		return accId;
	}

	public void setAccId(long accId) {
		this.accId = accId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}
	
}
