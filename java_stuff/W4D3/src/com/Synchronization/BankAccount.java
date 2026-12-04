package com.Synchronization;

public class BankAccount {
	
	private int balance = 10000;
	
	synchronized public void deposit(int amount) {
		System.out.println(Thread.currentThread().getName() + " is depositing: " + amount);
		int newBalance = balance + amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		balance = newBalance;
		System.out.println("Balance is equal to: " + balance);
	}
	
	synchronized public void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName() + " is withdrawing: " + amount);
		int newBalance = amount > balance ? 0 : balance - amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		balance = newBalance;
		System.out.println("Balance is equal to: " + balance);
	}
	
	synchronized public void checkBalance() {
		System.out.println("Current balance is: " + balance);
	}
	
}
