package com.banking;

import java.util.List;
import java.util.Scanner;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

public interface BankOperations {
	// create operations
	public int createCustomer(Scanner sc);
	public long createAccount(Scanner sc);
	
	// read operations
	public Customer getCustomer(Scanner sc);
	public void getBalance(Scanner sc);
	public List<Transaction> getTransactionHistory(Scanner sc);
	
	// action operations
	public void deposit(Scanner sc) throws InvalidAccountException;
	public void withdraw(Scanner sc) throws InvalidAccountException, InsufficientBalanceException;
	public void transfer(Scanner sc) throws InvalidAccountException, InsufficientBalanceException;
}
