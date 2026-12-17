package com.banking;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

public interface BankOperations {
	// customer operations
	public Integer createCustomer(String name, String email, String number) throws SQLException;
	public Customer getCustomer(int id) throws SQLException;
	public List<Customer>getCustomers() throws SQLException;
	public List<Account> getAccountsForCustomer(int custId) throws SQLException;
	
	// account operations
	public Long createAccount(int custId, String accType) throws SQLException;
	public Account getAccount(long id) throws InvalidAccountException, SQLException;
	public List<Account> getAccounts() throws InvalidAccountException, SQLException;

	// transaction operations
	public Transaction getTransaction(int transId) throws SQLException;
	public List<Transaction> getTransactions(long accId) throws InvalidAccountException, SQLException;
	public void deposit(long accId, BigDecimal value) throws InvalidAccountException, SQLException, IllegalArgumentException;
	public void withdraw(long accId, BigDecimal value) throws InvalidAccountException, InsufficientBalanceException, SQLException;
	public String transfer(long fromAcc, long toAcc, BigDecimal amount) throws InvalidAccountException, InsufficientBalanceException, SQLException;
}
