package com.cts;

import java.util.PriorityQueue;
import java.util.Queue;

public class TestPriorityQueue {

	static public void main(String[] args) {
		Queue<Integer> queue = new PriorityQueue<>();
		queue.add(4);
		queue.add(2);
		queue.add(1);
		queue.add(3);
		System.out.println(queue);
		System.out.println("Remove first: " + queue.poll());
		System.out.println(queue);
	}
}
