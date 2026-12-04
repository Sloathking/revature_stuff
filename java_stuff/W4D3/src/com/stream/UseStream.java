package com.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> memberNames = new ArrayList<>();
		memberNames.add("Jonathan Joestar");
		memberNames.add("Joeseph Joestar");
		memberNames.add("Dio Brando");
		memberNames.add("Lisa Lisa");
		memberNames.add("Dio Brando");
		
		memberNames.stream()
		.filter(s -> s.startsWith("J"))
		.map(String::toUpperCase)
		.sorted()
		.forEach(System.out::println);
		
		List<String> res = memberNames.stream()
				.sorted()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(res);
		
		boolean match1 = memberNames.stream().anyMatch(s -> s.startsWith("Br"));
		System.out.println(match1);
		
		boolean match2 = memberNames.stream().allMatch(s -> s.startsWith("J"));
		System.out.println(match2);
		
		long count = memberNames.stream().filter(s -> s.startsWith("J")).count();
		System.out.println(count);
		
		memberNames.stream().distinct().forEach(System.out::println);
		System.out.println();
		
		memberNames.stream().limit(2).forEach(System.out::println);
		System.out.println();
		
		memberNames.stream().skip(3).limit(2).forEach(System.out::println);
	}

}
