package com.cts;

import java.util.Stack;

public class TestStack {
	
	public static void main(String[] args) {
		Stack<Integer> s = new Stack<>();
		s.push(1);
		s.push(2);
		s.push(3);
		s.push(4);
		System.out.println(s);
		System.out.println("Top: " + s.pop());
		System.out.println(s);
		System.out.println("Top: " + s.pop());
		System.out.println(s);
		System.out.println("Top: " + s.pop());
		System.out.println(s);
		System.out.println("Top: " + s.pop());
		System.out.println(s);
		System.out.println("Top: " + s.pop());
		System.out.println(s);
	}
}
