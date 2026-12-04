package com.Lambda.person;

import java.util.Arrays;
import java.util.List;

public class UsePerson {

	public static void main(String[] args) {
		List<Person> personList= Arrays.asList(
				new Person(" Sams","DSouza",21),
				new Person(" Marry","James",22),
				new Person(" Maggi","Rouf",23));
		
		// without lambda
		for (Person p : personList)
			System.out.println(p);
		
		// with lambda
		personList.forEach(p -> System.out.println("Age: " + p.getAge() + " First Name: " + p.getFirstName() + " Last Name: " + p.getLastName()));
	}
}
