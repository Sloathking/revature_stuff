package com.cts;

import java.util.Set;
import java.util.HashSet;

public class TestSet {

	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		set.add("First");
		set.add("Second");
		set.add("Third");
		set.add("Fourth");
		set.add("Fifth");
		set.add("Sixth");
		
		System.out.println(set);
		
		set.add("First");
		System.out.println(set);
		
		Set<String> set1 = new HashSet<>();
		set1.add("1");
		set1.add("2");
		set1.add("3");
		set1.add("4");
		
		set.addAll(set1);
		System.out.println(set);
		System.out.println(set1);
		if (set1.containsAll(set))
			System.out.println("set is a subset of set1");
	}
	
}
