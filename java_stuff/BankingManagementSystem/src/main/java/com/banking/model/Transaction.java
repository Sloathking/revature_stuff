package com.banking.model;

import java.time.LocalDateTime;

public class Transaction {
	private int transactionId;
	private int accountNumber;
	private String transactionType;
	private double amount;
	private String transactionRef;
	private LocalDateTime transactionDate;
	
	public Transaction() {}
	
	public Transaction(int transId, int accNum, String transType, double amt, String transRef) {
		this.transactionId = transId;
		this.accountNumber = accNum;
		this.transactionType = transType;
		this.amount = amt;
		this.transactionRef = transRef;
		this.transactionDate = LocalDateTime.now();
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", accountNumber=" + accountNumber + ", transactionType="
				+ transactionType + ", amount=" + amount + ", transactionRef=" + transactionRef + ", transactionDate="
				+ transactionDate + "]";
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getTransactionRef() {
		return transactionRef;
	}

	public void setTransactionRef(String transactionRef) {
		this.transactionRef = transactionRef;
	}

	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDateTime transactionDate) {
		this.transactionDate = transactionDate;
	}
	
}
