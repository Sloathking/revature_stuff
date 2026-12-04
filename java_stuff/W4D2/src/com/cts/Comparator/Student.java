package com.cts.Comparator;

public class Student {

	private int rollNum;
	private int age;
	private String name;
	
	public Student(int rollNum, int age, String name) {
		super();
		this.rollNum = rollNum;
		this.age = age;
		this.name = name;
	}

	public int getRollNum() {
		return rollNum;
	}

	public void setRollNum(int rollNum) {
		this.rollNum = rollNum;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [rollNum=" + rollNum + ", age=" + age + ", name=" + name + "]";
	}
	
}
