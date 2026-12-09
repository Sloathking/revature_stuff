package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
	private int transactionId;
	private long accountNumber;
	private String transactionType;
	private BigDecimal amount;
	private String transactionRef;
	private LocalDateTime transactionDate;
	
	public Transaction() {}
	
	public Transaction(int transId, long accNum, String transType, BigDecimal amt, String transRef) {
		this.transactionId = transId;
		this.accountNumber = accNum;
		this.transactionType = transType;
		this.amount = amt;
		this.transactionRef = transRef;
		this.transactionDate = LocalDateTime.now();
	}

	@Override
	public String toString() {
		return "Transaction ID: " + transactionId
				+ " | Account Number: " + accountNumber
				+ " | Transaction Type: " + transactionType
				+ " | Amount: " + amount
				+ " | Transaction Reference: " + transactionRef
				+ " | Transaction Date: " + transactionDate;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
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
