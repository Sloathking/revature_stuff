package com.dp;

public class SingletonClassDemo {

	public static void main(String[] args) {
		Singleton obj1 = Singleton.getInstance();
		Singleton obj2 = Singleton.getInstance();
		
		System.out.println(obj1.equals(obj2));
	}
}
