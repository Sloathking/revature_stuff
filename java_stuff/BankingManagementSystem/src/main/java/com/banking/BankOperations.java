package com.banking;

import java.util.List;
import java.util.Scanner;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

public interface BankOperations {
	// customer operations
	public int insertCustomer(String name, String email, String number);
	public void createCustomer(Scanner sc);
	public Customer getCustomer(int id);
	public List<Customer>getCustomers();
	public void updateCustomer(Customer cust);
	public void updateCustomerInfo(Scanner sc);
	
	// account operations
	public long insertAccount(int custId, String accType, double balance);
	public void createAccount(Scanner sc);
	public Account getAccount(long id);
	public List<Account> getAccounts();
	public void updateBalance(long accId, double val);

	// transaction operations
	public Transaction getTransaction(Scanner sc);
	public List<Transaction> getTransactions(long accId);
	public void deposit(Scanner sc) throws InvalidAccountException;
	public void withdraw(Scanner sc) throws InvalidAccountException, InsufficientBalanceException;
	public void transfer(Scanner sc) throws InvalidAccountException, InsufficientBalanceException;
}
