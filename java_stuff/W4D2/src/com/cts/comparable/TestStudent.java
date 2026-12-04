package com.cts.comparable;

import java.util.ArrayList;
import java.util.Collections;

public class TestStudent {

	public static void main(String[] args) {
		ArrayList<Student> studentList = new ArrayList<>();
		studentList.add(new Student(1, 18, "Alice"));
		studentList.add(new Student(2, 20, "Steve"));
		studentList.add(new Student(3, 19, "Gwen"));
		studentList.add(new Student(4, 21, "Burt"));
		System.out.println(studentList);
		
		Collections.sort(studentList);
		System.out.println(studentList);
		
		for (Student s : studentList)
			System.out.println(s);
	}

}
