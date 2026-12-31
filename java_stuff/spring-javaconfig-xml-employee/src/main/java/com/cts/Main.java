package com.cts;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cts.beans.Department;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Department dept = context.getBean("dept1", Department.class);
		
		dept.display();
		
		context.close();
	}
}
