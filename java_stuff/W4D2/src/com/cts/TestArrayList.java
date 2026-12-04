package com.cts;

import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Iterator;

public class TestArrayList {

	public static void main(String[] args) {
//		ArrayList<String> stringArray = new ArrayList<>();
		List<String> stringList = new ArrayList<>();
		stringList.add("First");
		stringList.add("Second");
		stringList.add("Third");
		stringList.add("First");
		System.out.println(stringList);
		
//		for  (int i = 0; i  < stringList.size(); ++i)
//			System.out.println(stringList.get(i));
//		
//		for (String s : stringList)
//			System.out.println(s);
		
		Iterator<String> it = stringList.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		
		ListIterator<String> it2 = stringList.listIterator();
		while (it2.hasNext())
			System.out.println(it2.next());
		while (it2.hasPrevious())
			System.out.println(it2.previous());
		
		System.out.println("Size: " + stringList.size());
		
		System.out.println(stringList.contains("First"));
		System.out.println(stringList.indexOf("First"));
		System.out.println(stringList.lastIndexOf("First"));
		
		stringList.add("1");
		
		List items = new ArrayList();
		items.add("Test");
		items.add(1);
		for (Object o : items) {
			System.out.println(o);
			System.out.println(((String)o).length());
		}
	}

}
