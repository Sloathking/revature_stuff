package com.banking;

import java.util.List;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

public interface BankOperations {
	// customer operations
	public Integer createCustomer(String name, String email, String number);
	public Customer getCustomer(int id);
	public List<Customer>getCustomers();
	
	// account operations
	public Long createAccount(int custId, String accType);
	public Account getAccount(long id);
	public List<Account> getAccounts();
	public void updateBalance(long accId, double val);

	// transaction operations
	public Transaction getTransaction();
	public List<Transaction> getTransactions(long accId);
	public void deposit() throws InvalidAccountException;
	public void withdraw() throws InvalidAccountException, InsufficientBalanceException;
	public void transfer() throws InvalidAccountException, InsufficientBalanceException;
}
