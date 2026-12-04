package com.Synchronization;

public class UseBank {
	
	public static void main(String[] args) {
		BankAccount ba = new BankAccount();
		
		Thread t1 = new Thread(() -> ba.withdraw(100), "Customer-1");
		Thread t2 = new Thread(() -> ba.deposit(100), "Customer-2");
		Thread t3 = new Thread(() -> ba.withdraw(100), "Customer-3");
		
		t1.setPriority(Thread.MAX_PRIORITY);
		t2.setPriority(Thread.MIN_PRIORITY);
		
		t1.start();
		t2.start();
		t3.start();
		try {
			t1.join();
			t2.join();
			t3.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		ba.checkBalance();
	}
}
