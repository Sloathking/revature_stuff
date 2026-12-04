package com.cts.Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class TestStudentCompare {

	public static void main(String[] args) {
		ArrayList<Student> studentList = new ArrayList<>();
		studentList.add(new Student(1, 18, "Alice"));
		studentList.add(new Student(2, 20, "Steve"));
		studentList.add(new Student(3, 19, "Gwen"));
		studentList.add(new Student(4, 21, "Burt"));
		
		Scanner sc = new Scanner(System.in);
		System.out.print("1 for Age | 2 for Name ");
		int sort = sc.nextInt();
		
		Iterator<Student> it;
		
		switch (sort) {
		case 1:
			Collections.sort(studentList, new AgeComparator());
			it = studentList.iterator();
			while (it.hasNext())
				System.out.println(it.next());
			break;
		case 2:
			Collections.sort(studentList, new NameComparator());
			it = studentList.iterator();
			while (it.hasNext())
				System.out.println(it.next());
			break;
		default:
			System.out.println("Invalid choice!");
			break;
		}
		
		sc.close();
	}
}
