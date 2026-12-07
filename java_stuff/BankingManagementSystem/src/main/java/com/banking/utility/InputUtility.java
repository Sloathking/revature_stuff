package com.banking.utility;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputUtility {
	
	private static final Scanner sc = new Scanner(System.in);
	
	private InputUtility() { }
	
	public static void close() {
		sc.close();
	}
	
	public static void pause() {
		sc.nextLine();
		sc.close();
	}
	
	public static Long readLong(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				return Long.parseLong(sc.nextLine().trim());
			}
			catch (NumberFormatException e) {
				System.out.println("Please enter a valid whole number");
			}
		}
	}
	
	public static Integer readInt(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				return Integer.parseInt(sc.nextLine().trim());
			}
			catch (NumberFormatException e) {
				System.out.println("Please enter a valid number");
			}
		}
	}
	
	// string
	public static String readString(String prompt) {
		while (true) {
			System.out.print(prompt);
			String line = sc.nextLine().trim();
			if (!line.isEmpty()) return line;
			System.out.println("Input cannot be empty.");
		}
	}
	
	// double
	public static BigDecimal readAmount(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				BigDecimal value = new BigDecimal(sc.nextLine().trim());
				if (value.compareTo(BigDecimal.ZERO) > 0) return value;
				System.out.println("Amount must be greater than zero.");
			}
			catch (NumberFormatException e) {
				System.out.println("Please enter a valid whole number");
			}
		}
	}
	
}
