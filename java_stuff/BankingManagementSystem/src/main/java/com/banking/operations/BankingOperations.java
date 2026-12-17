package com.banking.operations;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;
import com.banking.utility.NumberGenerator;

public class BankingOperations implements BankOperations {

	@Override
	public Integer createCustomer(String name, String email, String phoneNumber) throws SQLException {
		String sql = "insert into customers (customer_name, email, phone) values (?, ?, ?)";
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				) {
			st.setString(1, name);
			st.setString(2, email);
			st.setString(3, phoneNumber);
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1) System.out.println("Failed to insert correct number of rows");
			try (ResultSet keys = st.getGeneratedKeys()) {
				if (keys.next()) return keys.getInt(1);
				throw new SQLException("No customer ID was generated");
			}
		}
	}
	
	@Override
	public Customer getCustomer(int id) throws SQLException {
		String sql = "select customer_id, customer_name, email, phone from customers where customer_id = ?";
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setInt(1, id);
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next()) return mapCustomer(rs);
				else throw new SQLException("No customer account was found.");
			}
		}
	}
	
	@Override
	public List<Customer>getCustomers() throws SQLException {
		String sql = "select customer_id, customer_name, email, phone from customers";
		List<Customer> res = new ArrayList<>();
		
		try (
				Connection conn = DBConnection.getConnection();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql);
				) {
			while (rs.next()) {
				res.add(mapCustomer(rs));
			}
		}
		
		return res;
	}
	
	@Override
	public List<Account> getAccountsForCustomer(int custId) throws SQLException {
		String sql = "select account_number, customer_id, account_type, balance, created_date from accounts where customer_id = ?";
		List<Account> res = new ArrayList<>();
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setInt(1, custId);
			try (ResultSet rs = st.executeQuery()) {
				while (rs.next())
					res.add(mapAccount(rs));
			}
		}
		
		return res;
	}

	@Override
	public Long createAccount(int custId, String accType) throws SQLException {
		String sql = "insert into accounts (customer_id, account_type) values (?, ?)";
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				) {
			getCustomer(custId);
			st.setInt(1, custId);
			st.setString(2, accType);
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1) System.out.println("Failed to insert correct number of rows");
			try (ResultSet rs = st.getGeneratedKeys()) {
				if (rs.next()) return rs.getLong(1);
				else throw new SQLException("Account not created!");
			}
		}
	}
	
	@Override
	public Account getAccount(long id) throws InvalidAccountException, SQLException {
		String sql = "select account_number, customer_id, account_type, balance, created_date from accounts where account_number = ?";
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setLong(1, id);
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next())
					return mapAccount(rs);
				else throw new InvalidAccountException("Account not found: " + id);
			}
		}
	}
	
	@Override
	public List<Account> getAccounts() throws SQLException {
		String sql = "select account_number, customer_id, account_type, balance, created_date from accounts";
		List<Account> res = new ArrayList<>();
		
		try (
				Connection conn = DBConnection.getConnection();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql);
				) {
			while (rs.next()) {
				res.add(mapAccount(rs));
			}
		}
		
		return res;
	}
	
	private BigDecimal getBalanceForUpdate(Connection conn, long accId) throws InvalidAccountException, SQLException {
		String sql = "select balance from accounts where account_number = ? for update";
		try(PreparedStatement st = conn.prepareStatement(sql)) {
			st.setLong(1, accId);
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next()) return rs.getBigDecimal("balance");
				else throw new InvalidAccountException("Account not found: " + accId);
			}
		}
	}
	
	private void adjustBalance(Connection conn, long accId, BigDecimal amount) throws SQLException {
		String sql = "update accounts set balance = balance + ? where account_number = ?";
		try(PreparedStatement st = conn.prepareStatement(sql)) {
			st.setBigDecimal(1, amount);
			st.setLong(2, accId);
			if (st.executeUpdate() != 1)
				throw new SQLException("Balance update failed for account: " + accId);
		}
	}
	
	private void insertTransaction(Connection conn, long accId, String type, BigDecimal amount, String ref) throws SQLException {
		String sql = "insert into transactions (account_number, transaction_type, amount, transaction_ref) values (?, ?, ?, ?)";
		try (PreparedStatement st = conn.prepareStatement(sql)) {
			st.setLong(1, accId);
			st.setString(2, type);
			st.setBigDecimal(3, amount);
			st.setString(4, ref);
			if (st.executeUpdate() != 1)
				throw new SQLException("Transaction insert failed for account: " + accId);
		}
	}
	
	@Override
	public Transaction getTransaction(int transId) throws SQLException {
		String sql = "select transaction_id, account_number, transaction_type, amount, transaction_ref, transaction_date from transactions where transaction_id = ?";
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setInt(1, transId);
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next())
					return mapTransaction(rs);
				else throw new SQLException("No transaction found!");
			}
		}
	}

	@Override
	public List<Transaction> getTransactions(long accId) throws InvalidAccountException, SQLException {
		if (getAccount(accId) == null)
			throw new InvalidAccountException("Account not found: " + accId);
		
		String sql = "select transaction_id, account_number, transaction_type, amount, transaction_ref, transaction_date from transactions where account_number=?";
		List<Transaction> res = new ArrayList<>();
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setLong(1, accId);
			try (ResultSet rs = st.executeQuery()) {
				while (rs.next()) {
					res.add(mapTransaction(rs));
				}
			}
		}
		
		return res;
	}
	
	@Override
	public void deposit(long accId, BigDecimal amount) throws InvalidAccountException, SQLException, IllegalArgumentException {
		getAccount(accId);
		
		try (Connection conn = DBConnection.getConnection()) {
			conn.setAutoCommit(false);
			 try {
				 if (amount.compareTo(BigDecimal.ZERO) < 1)
					 throw new IllegalArgumentException("Negative amounts not allowed!");
				 
				 adjustBalance(conn, accId, amount);
				 insertTransaction(conn, accId, "DEPOSIT", amount,"DEP-" + NumberGenerator.generateRef());
				 
				 conn.commit();
			 }
			 catch (Exception e) {
				 conn.rollback();
				 throw e;
			 }
		}
	}

	@Override
	public void withdraw(long accId, BigDecimal amount) throws InvalidAccountException, InsufficientBalanceException, SQLException {
		getAccount(accId);
		
		try (Connection conn = DBConnection.getConnection()) {
			conn.setAutoCommit(false);
			 try {
				 if (amount.compareTo(BigDecimal.ZERO) < 1)
					 throw new IllegalArgumentException("Negative amounts not allowed!");
				 
				 BigDecimal currBal = getBalanceForUpdate(conn, accId);
				 
				 if (currBal.compareTo(amount) < 0)
					 throw new InsufficientBalanceException("Insufficient balance for withdrawal!");
				 
				 adjustBalance(conn, accId, amount.negate());;
				 insertTransaction(conn, accId, "WITHDRAWAL", amount.negate(), "WDL-" + NumberGenerator.generateRef());
				 
				 conn.commit();
			 }
			 catch (Exception e) {
				 conn.rollback();
				 throw e;
			 }
		}
	}

	@Override
	public String transfer(long fromAcc, long toAcc, BigDecimal amount) throws InvalidAccountException, InsufficientBalanceException, SQLException {
		if (fromAcc == toAcc)
			throw new InvalidAccountException("Sender and receiver accounts must be different");
		
		String ref = "TRF-" + NumberGenerator.generateRef();
		try (Connection conn = DBConnection.getConnection()) {
			conn.setAutoCommit(false);
			 try {
				 if (amount.compareTo(BigDecimal.ZERO) < 1)
					 throw new IllegalArgumentException("Negative amounts not allowed!");
				 
				 BigDecimal fromBal = getBalanceForUpdate(conn, fromAcc);
				 getBalanceForUpdate(conn, toAcc);
				 
				 if (fromBal.compareTo(amount) < 0)
					 throw new InsufficientBalanceException("Insufficient balance for transfer!");
				 
				 adjustBalance(conn, fromAcc, amount.negate());
				 adjustBalance(conn, toAcc, amount);
				 insertTransaction(conn, fromAcc, "TRANSFER", amount.negate(), ref);
				 insertTransaction(conn, toAcc, "TRANSFER", amount, ref);
				 
				 conn.commit();
				 return ref;
			 }
			 catch (Exception e) {
				 conn.rollback();
				 throw e;
			 }
		}
	}
	
	private Customer mapCustomer(ResultSet rs) throws SQLException {
		Customer temp = new Customer();
		temp.setId(rs.getInt("customer_id"));
		temp.setName(rs.getString("customer_name"));
		temp.setEmail(rs.getString("email"));
		temp.setPhoneNumber(rs.getString("phone"));
		return temp;
	}
	
	private Account mapAccount(ResultSet rs) throws SQLException {
		Account temp = new Account();
		temp.setAccId(rs.getLong("account_number"));
		temp.setCustomerId(rs.getInt("customer_id"));
		temp.setAccountType(rs.getString("account_type"));
		temp.setBalance(rs.getBigDecimal("balance"));
		temp.setCreatedDate(rs.getDate("created_date").toLocalDate());
		return temp;
	}
	
	private Transaction mapTransaction(ResultSet rs) throws SQLException {
		Transaction temp = new Transaction();
		temp.setTransactionId(rs.getInt("transaction_id"));
		temp.setAccountNumber(rs.getLong("account_number"));
		temp.setTransactionType(rs.getString("transaction_type"));
		temp.setAmount(rs.getBigDecimal("amount"));
		temp.setTransactionRef(rs.getString("transaction_ref"));
		temp.setTransactionDate(rs.getTimestamp("transaction_date").toLocalDateTime());
		return temp;
	}
	
}
