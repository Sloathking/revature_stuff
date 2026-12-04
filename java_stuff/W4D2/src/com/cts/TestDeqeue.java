package com.cts;

import java.util.ArrayDeque;
import java.util.Deque;

public class TestDeqeue {

	public static void main(String[] args) {
		Deque<Integer> deque = new ArrayDeque<>();
		deque.addLast(30);
		deque.addLast(40);
		deque.addLast(50);
		deque.addLast(60);
		System.out.println(deque);
		deque.addFirst(10);
		deque.addFirst(20);
		deque.addFirst(70);
		deque.addFirst(80);
		System.out.println(deque);
		
		System.out.println("First element: " + deque.peekFirst());
		System.out.println(deque);
		System.out.println("Last element: " + deque.peekLast());
		System.out.println(deque);
		
		System.out.println("Poll first element: " + deque.pollFirst());
		System.out.println(deque);
		System.out.println("Poll last element: " + deque.pollLast());
		System.out.println(deque);
	}
}
