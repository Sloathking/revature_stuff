package com.cts;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueue {

	static public void main(String[] args) {
		Queue<Integer> iQ= new LinkedList<>();
		for (int i = 1; i < 10; ++i)
			iQ.add(i);
		
		System.out.println(iQ);
		System.out.println("Front element of queue: " + iQ.peek());
		
		System.out.println("poll() on a queue: " + iQ.poll());
		System.out.println(iQ);
		System.out.println("Front element of queue: " + iQ.peek());
		
		System.out.println("remove(): " + iQ.remove());
		System.out.println(iQ);
		
		
	}
}
