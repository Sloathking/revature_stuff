package com.banking;

import java.util.Scanner;
import java.util.List;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;

import com.banking.operations.BankingOperations;
import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

public class Main {

	public static void main(String[] args) {
		// Application entry point; displays the menu and controls the console workflow
		boolean running = true;
		
		BankOperations bank = new BankingOperations();
		
		Scanner sc = new Scanner(System.in);
		
		while (running) {
			printMenu();
			try {
				int choice = sc.nextInt();
				sc.nextLine();
			
				switch (choice) {
				case 1:	// Create Customer
					bank.createCustomer(sc);
					break;
				case 2:	// Create bank account
					bank.createAccount(sc);
					break;
				case 3:	// View customer details
					bank.getCustomer(sc);
					break;
				case 4:	// Deposit money
					bank.deposit(sc);
					break;
				case 5:	// Withdraw money
					bank.withdraw(sc);
					break;
				case 6:	// Check account balance
					bank.getBalance(sc);
					break;
				case 7:	// Transfer money
					bank.transfer(sc);
					break;
				case 8:	// View transaction history
					bank.getTransactionHistory(sc);
					break;
				case 9:	// Exit
					running = false;
					System.out.println("Exiting Management System");
					break;
				default: System.out.println("Invalid option!");
					break;
				}
			}
			catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Only enter a valid number choice!");
			}
			catch (InvalidAccountException e) {
				e.printStackTrace();
			}
			catch (InsufficientBalanceException e) {
				e.printStackTrace();
			}
		}
		sc.close();
	}
	
	public static void printMenu() {
		System.out.println("=====================================");
		System.out.println("      BANKING MANAGEMENT SYSTEM      ");
		System.out.println("=====================================");
		System.out.println();
		System.out.println("1. Create Customer");
		System.out.println("2. Create Bank Account");
		System.out.println("3. View Customer Details");
		System.out.println("4. Deposit Money");
		System.out.println("5. Withdraw Money");
		System.out.println("6. Check Account Balance");
		System.out.println("7. Transfer Money");
		System.out.println("8. View Transaction History");
		System.out.println("9. Exit");
		System.out.print("Enter your choice: ");
	}
}
