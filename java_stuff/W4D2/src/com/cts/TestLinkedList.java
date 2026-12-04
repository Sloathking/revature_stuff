package com.cts;

import java.util.List;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.LinkedList;

public class TestLinkedList {
	
	public static void main(String[] args) {
		List<String> list = new LinkedList<>();
		list.add("First");
		list.add("Second");
		list.add("Third");
		list.add("Fourth");
		list.add("Fifth");
		list.add("Sixith");
		
		System.out.println(list.get(2));
		
		for (String item : list)
			System.out.println(item);
		
		Iterator<String> iter = list.iterator();
		while (iter.hasNext())
			System.out.println(iter.next());
		
		ListIterator<String> iter2 = list.listIterator();
		while (iter2.hasNext())
			System.out.println(iter2.next());
	}
	
}
