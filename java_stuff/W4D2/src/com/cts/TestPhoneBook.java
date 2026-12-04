package com.cts;

import java.util.HashMap;
import java.util.Map;

public class TestPhoneBook {

	public static void main(String[] ars) {
		Map<String, String> book = new HashMap<>();
		book.put("Steve", "1234567890");
		book.put("Alice", "1234567890");
		book.put("Amanda", "1234567890");
		book.put("Garth", "1234567890");
		System.out.println("Steve's #: " + book.get("Steve"));
		if (book.containsKey("Stewie")) {
			System.out.println("Stewie's #: " + book.get("Stewie"));
		}
		else {
			System.out.println("No entry.");
		}
		
		for (String key : book.keySet())
			System.out.println(key);
		
		for (String val : book.values())
			System.out.println(val);
		
		for (Map.Entry<String, String> entry : book.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}
}
