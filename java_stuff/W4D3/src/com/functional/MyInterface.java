package com.functional;

@FunctionalInterface
public interface MyInterface {
	
	// static variable, implicit - public static final
	int count = 10;

	public double getInterestTotal();
	
	default void show() {
		System.out.println("Default method in interface");
	}
	
	static void print() {
		System.out.println("Count: " + count);
	}
	
//	public void display();
}
