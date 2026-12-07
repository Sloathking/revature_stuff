package com.banking;

import java.util.List;

import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;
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
		while (running) {
			printCustomerMenu();
			int choice = InputUtility.readInt("");
			switch (choice) {
			case 1:
			{
				System.out.println("Creating new customer...");
				String name = InputUtility.readString("Name: ");
				String email = InputUtility.readString("Email: ");
				String phone = InputUtility.readString("Phone: ");
				Integer id = bank.createCustomer(name, email, phone);
				System.out.println("Customer created! ID: " + id);
				break;
			}
			case 2:
			{
				Integer id = InputUtility.readInt("Enter Customer ID: ");
				Customer temp = bank.getCustomer(id);
				System.out.println(temp);
				break;
			}
			case 3:
				List<Customer> customers = bank.getCustomers();
				for (Customer c : customers)
					System.out.println(c);
				InputUtility.pause();
				break;
			case 4:
				running = false;
				break;
			}
		}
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
		while (running) {
			printAccMenu();
			int choice = InputUtility.readInt("Enter your choice: ");
			switch (choice) {
			case 1:
			{
				int custId = InputUtility.readInt("Enter Customer ID: ");
				String accType = InputUtility.readString("Enter Account Type: ");
				Long id = bank.createAccount(custId, accType);
				System.out.println("Account Created! ID: " + id);
				InputUtility.pause();
				break;
			}
			case 2:
			{
				long id = InputUtility.readLong("Enter account number: ");
				Account acc = bank.getAccount(id);
				System.out.println(acc);
				InputUtility.pause();
				break;
			}
			case 3:
			{
				List<Account> accs = bank.getAccounts();
				for (Account a : accs)
					System.out.println(a);
				InputUtility.pause();
				break;
			}
			case 4:
				running = false;
				break;
			}
		}
	}
	
	private static void transactionManagement() {
		boolean running = true;
		while (running) {
			printTransMenu();
			int choice = InputUtility.readInt("Enter your choice: ");
			switch (choice) {
			case 1:
			{
				long accId = InputUtility.readLong("Enter account number: ");
				List<Transaction> transactions = bank.getTransactions(accId);
				for (Transaction t : transactions)
					System.out.println(t);
				break;
			}
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				running = false;
				break;
			}
		}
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
	
}
