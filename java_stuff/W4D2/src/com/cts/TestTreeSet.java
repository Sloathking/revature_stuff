package com.cts;

import java.util.TreeSet;

public class TestTreeSet {

	public static void main(String[] args) {
		TreeSet<Integer> treeSet = new TreeSet<>();
		for (int i = 10; i > 0; --i)
			treeSet.add(i);
		System.out.println(treeSet);
		
		TreeSet<String> tree2 = new TreeSet<>();
		tree2.add("Steve");
		tree2.add("Amanda");
		tree2.add("Burt");
		tree2.add("Gwen");
		System.out.println(tree2);
	}
}
