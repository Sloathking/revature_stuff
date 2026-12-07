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

// Declares banking operations that the application supports
public class BankingOperations implements BankOperations {
	
	@Override
	public int insertCustomer(String name, String email, String number) {
		String sql = "insert into customers (customer_name, email, phone) values (?, ?, ?)";
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				) {
			st.setString(1, name);
			st.setString(2, email);
			st.setString(3, number);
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
	public void createCustomer(Scanner sc) {
		System.out.println("Creat new customer...");
		
		System.out.print("Enter customer name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter customer email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter customer phone number: ");
		String phoneNumber = sc.nextLine();
		
		int id = insertCustomer(name,  email, phoneNumber);
		if (id != -1)
			System.out.println("Customer created - ID: " + id);
		else
			System.out.println("Customer not created.");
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
	public void updateCustomer(Customer cust) {
		String sql = "update customers set customer_name=?, email=?, phone=? where customer_id=?";
		
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setString(1, cust.getName());
			st.setString(2, cust.getEmail());
			st.setString(3, cust.getPhoneNumber());
			st.setInt(4, cust.getId());
			
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1)
				System.out.println("Failed to update correct number of rows");
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void updateCustomerInfo(Scanner sc) {
		System.out.print("Enter Customer ID to update: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		Customer cust = getCustomer(id);
		if (cust == null) {
			System.out.println("No account found.");
			return;
		}
		
		System.out.println("Fields: Name, Email, Phone");
		System.out.print("Which field to update? ");
		String choice = sc.nextLine();
		if (choice.equalsIgnoreCase("Name")) {
			System.out.print("Enter new name: ");
			String name = sc.nextLine();
			cust.setName(name);
		}
		else if (choice.equalsIgnoreCase("Email")) {
			System.out.print("Enter new email: ");
			String email = sc.nextLine();
			cust.setEmail(email);
		}
		else if (choice.equalsIgnoreCase("Phone")) {
			System.out.print("Enter new phone number: ");
			String phone = sc.nextLine();
			cust.setPhoneNumber(phone);
		}
		else {
			System.out.println("Invalid field selected!");
			return;
		}
		
		updateCustomer(cust);
	}
	
	@Override
	public long insertAccount(int custId, String accType, double balance) {
		String sql = "insert into accounts (customer_id, account_type, balance) values (?, ?, ?)";
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				) {
			st.setInt(1, custId);
			st.setString(2, accType);
			st.setDouble(3, balance);
			int rowsAffected = st.executeUpdate();
			if (rowsAffected != 1) System.out.println("Failed to insert correct number of rows");
			try (ResultSet keys = st.getGeneratedKeys()) {
				if (keys.next())
					return keys.getLong(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return -1;
	}

	@Override
	public void createAccount(Scanner sc) {
		System.out.println("Creating new account...");
		
		System.out.print("Enter customer ID: ");
		int custId = sc.nextInt();
		sc.nextLine();
		String accType = "";
		
		boolean running = true;
		try {
			while (running) {
				System.out.println("1 - Checking | 2 - Savings");
				System.out.print("Which type of account: ");
				int accChoice = sc.nextInt();
				sc.nextLine();
				switch (accChoice) {
				case 1:
					accType = "checking";
					running = false;
					break;
				case 2:
					running = false;
					accType = "savings";
					break;
				default:
					System.out.println("Invalid Choice");
				}
			}
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		
		long id = insertAccount(custId, accType, 0);
		System.out.println("Account Id: " + id);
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
	
	public void updateBalance(long accId, double val) {
		String sql = "update accounts set balance=(balance + ?) where account_number=?";
		
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement st = conn.prepareStatement(sql);
				) {
			st.setDouble(1, val);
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
	public Transaction getTransaction(Scanner sc) {
		return null;
	}

	@Override
	public List<Transaction> getTransactions(long accId) {
		List<Transaction> res = new ArrayList<>();
		
		return res;
	}
	
	@Override
	public void deposit(Scanner sc) throws InvalidAccountException {
		System.out.println("TODO: implement deposit()");
	}

	@Override
	public void withdraw(Scanner sc) throws InvalidAccountException, InsufficientBalanceException {
		System.out.println("TODO: implement withdraw()");
	}

	@Override
	public void transfer(Scanner sc) throws InvalidAccountException, InsufficientBalanceException {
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
