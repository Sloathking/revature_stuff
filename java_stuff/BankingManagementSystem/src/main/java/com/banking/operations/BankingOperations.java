package com.banking.operations;

import java.util.List;
import java.util.Scanner;

import com.banking.BankOperations;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.*;

// Declares banking operations that the application supports
public class BankingOperations implements BankOperations {

	@Override
	public int createCustomer(Scanner sc) {
		System.out.println("Creating new customer...");
		
		System.out.print("Enter customer name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter customer email: ");
		String email = sc.nextLine();
		
		System.out.print("Enter customer phone number: ");
		String phoneNumber = sc.nextLine();
		
		return -1;
		
	}

	@Override
	public long createAccount(Scanner sc) {
		System.out.println("Creating new account...");
		
		System.out.print("Enter customer ID: ");
		int custId = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter account type: ");
		String accType = sc.nextLine();
		
		System.out.print("Enter account balance: ");
		double balance = sc.nextDouble();
		sc.nextLine();
		
		return -1;
	}

	@Override
	public Customer getCustomer(Scanner sc) {
		System.out.println("TODO: implement getCustomer - returns null");
		return null;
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
	public void getBalance(Scanner sc) {
		System.out.println("TODO: implement getBalance()");
	}

	@Override
	public void transfer(Scanner sc) throws InvalidAccountException, InsufficientBalanceException {
		System.out.println("TODO: impletment transfer()");
		
	}

	@Override
	public List<Transaction> getTransactionHistory(Scanner sc) {
		System.out.println("TODO: impletment getTransactionHistory()");
		return null;
	}
	
}
