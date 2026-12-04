package com.Multithreading.thread;

public class UseThread {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		
		t1.setName("Thread1");
		t2.setName("Thread2");
		
		t1.start();
		while (t1.getState() != Thread.State.TIMED_WAITING) {
			System.out.println(t1.getState());
		}
		try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		t2.start();
	}
	
}
