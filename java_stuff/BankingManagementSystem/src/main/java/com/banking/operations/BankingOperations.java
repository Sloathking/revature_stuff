package com.banking.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;
import com.banking.utility.InputUtility;

// Declares banking operations that the application supports
public class BankingOperations implements BankOperations {

	@Override
	public Integer createCustomer(String name, String email, String phoneNumber) {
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
				if (keys.next())
					return keys.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1;
	}
	
	@Override
	public Customer getCustomer(int id) {
		String sql = "select customer_id, customer_name, email, phone from customers where customer_id = ?";
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setInt(1, id);
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next()) {
					Customer temp = mapCustomer(rs);
					return temp;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public List<Customer>getCustomers() {
		String sql = "select customer_id, customer_name, email, phone from customers";
		List<Customer> res = new ArrayList<>();
		
		try (
				Connection conn = DBConnection.getConnection();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql);
				) {
			while (rs.next()) {
				Customer cust = mapCustomer(rs);
				res.add(cust);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	@Override
	public Long createAccount(int custId, String accType) {
		String sql = "insert into accounts (customer_id, account_type) values (?, ?)";
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				) {
			st.setInt(1, custId);
			st.setString(2, accType);
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1) System.out.println("Failed to insert correct number of rows");
			try (ResultSet keys = st.getGeneratedKeys()) {
				if (keys.next())
					return keys.getLong(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	@Override
	public Account getAccount(long id) {
		String sql = "select account_number, customer_id, account_type, balance, created_date from accounts where account_number = ?";
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setLong(1, id);
			try (ResultSet rs = st.executeQuery()) {
				if (rs.next()) {
					Account temp = mapAccount(rs);
					return temp;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public List<Account> getAccounts() {
		String sql = "select account_number, customer_id, account_type, balance, created_date from accounts";
		List<Account> res = new ArrayList<>();
		
		try (
				Connection conn = DBConnection.getConnection();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql);
				) {
			while (rs.next()) {
				Account acc = mapAccount(rs);
				res.add(acc);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}
	
	public void updateBalance(long accId, double balance) {
		String sql = "update accounts set balance=? where account_number=?";
		
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setDouble(1, balance);
			st.setLong(2, accId);
			
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1)
				System.out.println("Failed to update correct number of rows");
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public Transaction getTransaction() {
		return null;
	}

	@Override
	public List<Transaction> getTransactions(long accId) {
		List<Transaction> res = new ArrayList<>();
		
		return res;
	}
	
	@Override
	public void deposit() throws InvalidAccountException {
		System.out.println("TODO: implement deposit()");
	}

	@Override
	public void withdraw() throws InvalidAccountException, InsufficientBalanceException {
		System.out.println("TODO: implement withdraw()");
	}

	@Override
	public void transfer() throws InvalidAccountException, InsufficientBalanceException {
		System.out.println("TODO: impletment transfer()");
		
	}
	
	private Customer mapCustomer(ResultSet res) throws SQLException {
		Customer temp = new Customer();
		temp.setId(res.getInt("customer_id"));
		temp.setName(res.getString("customer_name"));
		temp.setEmail(res.getString("email"));
		temp.setPhoneNumber(res.getString("phone"));
		return temp;
	}
	
	private Account mapAccount(ResultSet res) throws SQLException {
		Account temp = new Account();
		temp.setAccId(res.getLong("account_number"));
		temp.setCustomerId(res.getInt("customer_id"));
		temp.setAccountType(res.getString("account_type"));
		temp.setBalance(res.getDouble("balance"));
		temp.setCreatedDate(res.getDate("created_date").toLocalDate());
		return temp;
	}
	
}
