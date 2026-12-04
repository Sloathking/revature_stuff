package com.Lambda;

import java.util.ArrayList;

public class UseAddableLambda {

	public static void main(String[] args) {
		Addable ad1 = (a, b) -> (a + b);
		System.out.println(ad1.add(1, 2));
		
		Addable ad2 = (int a, int b) -> {return (a + b);};
		System.out.println(ad2.add(2, 3));
		
		ArrayList<String> strings = new ArrayList<>();
		strings.add("First");
		strings.add("Second");
		strings.add("Third");
		strings.add("Fourth");
		strings.forEach(s -> System.out.println(s));
	}
}
