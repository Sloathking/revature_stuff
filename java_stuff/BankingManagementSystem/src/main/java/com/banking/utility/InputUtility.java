package com.banking.utility;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputUtility {
	// long
	Long getLong() {
		try {
			Scanner sc = new Scanner(System.in);
			Long num = sc.nextLong();
			
			sc.close();
			return num;
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	// int
	Integer getInt() {
		try {
			Scanner sc = new Scanner(System.in);
			Integer num = sc.nextInt();
			sc.close();
			return num;
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	// string
	String getString() {
		try {
			Scanner sc = new Scanner(System.in);
			String s = sc.nextLine();
			sc.close();
			return s;
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	// double
	Double getDouble() {
		try {
			Scanner sc = new Scanner(System.in);
			Double num = sc.nextDouble();
			sc.close();
			return num;
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	// date
}
