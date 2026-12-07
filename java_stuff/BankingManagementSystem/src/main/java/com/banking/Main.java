package com.banking;

import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;

import com.banking.operations.BankingOperations;
import com.banking.model.*;

public class Main {
	
	public static Scanner sc = new Scanner(System.in);
	public static BankOperations bank = new BankingOperations();

	public static void main(String[] args) {
		// Application entry point; displays the menu and controls the console workflow
		boolean running = true;
		
		while (running) {
			printMenu();
			try {
				int choice = sc.nextInt();
				sc.nextLine();
			
				switch (choice) {
				case 1:	// Customers
					customerManagement();
					break;
				case 2:	// Accounts
					accountManagement();
					break;
				case 3:	// Transactions
					transactionManagement();
					break;
				case 4:	// Exit
					running = false;
					System.out.println("Exiting Management System");
					break;
				default: System.out.println("Invalid option!");
					break;
				}
			}
			catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Only enter numbers!");
			}
		}
		sc.close();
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
		System.out.print("Enter your choice: ");
	}
	
	private static void customerManagement() {
		boolean running = true;
		try {
			while (running) {
				printCustomerMenu();
				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					bank.createCustomer(sc);
					break;
				case 2:
					System.out.print("Enter Customer ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					Customer temp = bank.getCustomer(id);
					System.out.println(temp);
					break;
				case 3:
					List<Customer> customers = bank.getCustomers();
					for (Customer c : customers)
						System.out.println(c);
					sc.nextLine();
					break;
				case 4:
					running = false;
					break;
				}
			}
		}
		catch (InputMismatchException e) {
			sc.nextLine();
			System.out.println("Only enter numbers!");
		}
	}
	
	private static void printCustomerMenu() {
		System.out.println("=====================================");
		System.out.println("         CUSTOMER MANAGEMENT         ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Create Customer");
		System.out.println("2. See Customer");
		System.out.println("3. See All Customers");
		System.out.println("4. Back to Main Menu");
		System.out.print("Enter your choice: ");
	}
	
	private static void accountManagement() {
		boolean running = true;
		try {
			while (running) {
				printAccMenu();
				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					bank.createAccount(sc);
					break;
				case 2:
					System.out.print("Enter account number: ");
					long id = sc.nextLong();
					Account acc = bank.getAccount(id);
					System.out.println(acc);
					sc.nextLine();
					break;
				case 3:
					List<Account> accs = bank.getAccounts();
					for (Account a : accs)
						System.out.println(a);
					sc.nextLine();
					break;
				case 4:
					running = false;
					break;
				}
			}
		}
		catch (InputMismatchException e) {
			sc.nextLine();
			System.out.println("Only enter numbers!");
		}
	}
	
	private static void printAccMenu() {
		System.out.println("=====================================");
		System.out.println("         ACCOUNT MANAGEMENT          ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Create Account");
		System.out.println("2. See Customer Account");
		System.out.println("3. See All Accounts");
		System.out.println("4. Back to Main Menu");
		System.out.print("Enter your choice: ");
	}
	
	private static void transactionManagement() {
		boolean running = true;
		try {
			while (running) {
				printTransMenu();
				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				case 1:
					System.out.print("Enter account number: ");
					long accId = sc.nextLong();
					sc.nextLine();
					List<Transaction> transactions = bank.getTransactions(accId);
					for (Transaction t : transactions)
						System.out.println(t);
					break;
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
		catch (InputMismatchException e) {
			sc.nextLine();
			System.out.println("Only enter numbers!");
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
		System.out.print("Enter your choice: ");
	}
	
}
