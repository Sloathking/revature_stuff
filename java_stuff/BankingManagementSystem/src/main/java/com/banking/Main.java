package com.banking;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

public class Main {
	public static BankOperations bank = new BankingOperations();

	public static void main(String[] args) {
		// Application entry point; displays the menu and controls the console workflow
		boolean running = true;
		
		while (running) {
			printMenu();
			int choice = InputUtility.readInt("Enter your choice: ");
			switch (choice) {
			case 1:
				customerManagement();
				break;
			case 2:
				accountManagement();
				break;
			case 3:
				transactionManagement();
				break;
			case 4:
				running = false;
				System.out.println("Exiting Management System");
				break;
			default: System.out.println("Invalid option!");
				break;
			}
		}
		InputUtility.close();
	}
	
	public static void printMenu() {
		System.out.println("=====================================");
		System.out.println("      BANKING MANAGEMENT SYSTEM      ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Customers");
		System.out.println("2. Accounts");
		System.out.println("3. Transactions");
		System.out.println("4. Exit");
	}
	
	private static void printCustomerMenu() {
		System.out.println("=====================================");
		System.out.println("         CUSTOMER MANAGEMENT         ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Create Customer");
		System.out.println("2. Get Customer");
		System.out.println("3. Get All Customers");
		System.out.println("4. Back to Main Menu");
		System.out.print("Enter your choice: ");
	}
	
	private static void customerManagement() {
		boolean running = true;
		try {
			while (running) {
				printCustomerMenu();
				int choice = InputUtility.readInt("");
				switch (choice) {
				case 1:
					createCustomer();
					InputUtility.pause();
					break;
				case 2:
					getCustomer();
					InputUtility.pause();
					break;
				case 3:
					getCustomers();
					InputUtility.pause();
					break;
				case 4:
					running = false;
					break;
				}
			}
		}
		catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
			InputUtility.pause();
		}
	}
	
	private static void createCustomer() throws SQLException {
		System.out.println("Creating new customer...");
		String name = InputUtility.readString("Name: ");
		String email = InputUtility.readString("Email: ");
		String phone = InputUtility.readString("Phone: ");
		Integer id = bank.createCustomer(name, email, phone);
		System.out.println("Customer created! ID: " + id);
	}
	
	private static void getCustomer() throws SQLException {
		Integer id = InputUtility.readInt("Enter Customer ID: ");
		Customer temp = bank.getCustomer(id);
		System.out.println(temp);
	}
	
	private static void getCustomers() throws SQLException {
		List<Customer> customers = bank.getCustomers();
		for (Customer c : customers)
			System.out.println(c);
	}
	
	private static void printAccMenu() {
		System.out.println("=====================================");
		System.out.println("         ACCOUNT MANAGEMENT          ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Create Account");
		System.out.println("2. Get Customer Account");
		System.out.println("3. Get All Accounts");
		System.out.println("4. Back to Main Menu");
	}
	
	private static void accountManagement() {
		boolean running = true;
		try {
			while (running) {
				printAccMenu();
				int choice = InputUtility.readInt("Enter your choice: ");
				switch (choice) {
				case 1:
					createAccount();
					InputUtility.pause();
					break;
				case 2:
					getAccount();
					InputUtility.pause();
					break;
				case 3:
					getAccounts();
					InputUtility.pause();
					break;
				case 4:
					running = false;
					break;
				}
			}
		}
		catch (InvalidAccountException e) {
			System.out.println("Accout not found!");
			InputUtility.pause();
		}
		catch (SQLException e) {
			System.out.println("Databse error: " + e.getMessage());
			InputUtility.pause();
		}
	}
	
	private static void createAccount() throws SQLException {
		int custId = InputUtility.readInt("Enter Customer ID: ");
		int accChoic = InputUtility.readInt("Enter Account Type(1 - Checking | 2 - Savings): ");
		String accType;
		if (accChoic == 1) accType = "Checking";
		else if (accChoic == 2) accType = "Savings";
		else {
			System.out.println("Invalid Account Type.");
			return;
		}
		Long id = bank.createAccount(custId, accType);
		System.out.println("Account Created! ID: " + id);
	}
	
	private static void getAccount() throws SQLException, InvalidAccountException {
		long id = InputUtility.readLong("Enter account number: ");
		Account acc;
		acc = bank.getAccount(id);
		System.out.println(acc);
	}
	
	private static void getAccounts() throws InvalidAccountException, SQLException {
		List<Account> accs;
		accs = bank.getAccounts();
		for (Account a : accs)
			System.out.println(a);
	}
	
	private static void printTransMenu() {
		System.out.println("=====================================");
		System.out.println("        TRANSACTION MANAGEMENT       ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Get Transactions For Account");
		System.out.println("2. Deposit");
		System.out.println("3. Withdraw");
		System.out.println("4. Transfer");
		System.out.println("5. Back to Main Menu");
	}
	
	private static void transactionManagement() {
		boolean running = true;
		try {
			while (running) {
				printTransMenu();
				int choice = InputUtility.readInt("Enter your choice: ");
				switch (choice) {
				case 1:
					getTransactionsForAccount();
					InputUtility.pause();
					break;
				case 2:
					deposit();
					InputUtility.pause();
					break;
				case 3:
					withdraw();
					InputUtility.pause();
					break;
				case 4:
					transfer();
					InputUtility.pause();
					break;
				case 5:
					running = false;
					break;
				}
			}
		}
		catch (InvalidAccountException e) {
			System.out.println("Account not found!");
			InputUtility.pause();
		}
		catch (InsufficientBalanceException e) {
			System.out.println("Account balance insufficient!");
			InputUtility.pause();
		}
		catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
			InputUtility.pause();
		}
	}
	
	private static void getTransactionsForAccount() throws SQLException, InvalidAccountException {
		long accId = InputUtility.readLong("Enter account number: ");
		List<Transaction> transactions = bank.getTransactions(accId);
		for (Transaction t : transactions) {
			System.out.println(t);
			
		}
	}
	
	private static void deposit() throws SQLException, InvalidAccountException {
		long accId = InputUtility.readLong("Enter account number: ");
		BigDecimal amount = InputUtility.readAmount("Enter amount to deposit: ");
		bank.deposit(accId, amount);
	}
	
	private static void withdraw() throws SQLException, InvalidAccountException, InsufficientBalanceException {
		long accId = InputUtility.readLong("Enter account number: ");
		BigDecimal amount = InputUtility.readAmount("Enter amount to withdraw: ");
		bank.withdraw(accId, amount);
	}
	
	private static void transfer() throws SQLException, InvalidAccountException, InsufficientBalanceException {
		long fromAcc = InputUtility.readLong("Enter account number to withdraw from: ");
		long toAcc = InputUtility.readLong("Enter account number to deposit from: ");
		BigDecimal amount = InputUtility.readAmount("Enter amount to transfer: ");
		String ref = bank.transfer(fromAcc, toAcc, amount);
		System.out.println("Transaction Reference: " + ref);
	}
	
}
