package com.dp;


public class Singleton {
	private static Singleton instance;
	
	// private constructor, prevents creating from outside of class
	private Singleton() { 
		System.out.println("Singleton Object created");
	}
	
	public static Singleton getInstance() {
		if (instance == null)
			instance = new Singleton();
		return instance;
	}
	
	public static void display() {
		System.out.println("Hello from Singleton");
	}
}
