package com.cts.beans;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Employee implements InitializingBean, DisposableBean {
	private int id;
	private String name;
	private double salary;
	
//	public Employee(int id, String name, double salary) {
//		super();
//		this.id = id;
//		this.name = name;
//		this.salary = salary;
//	}
	
	public Employee() {
		super();
	}

//	@Override
//	public String toString() {
//		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
//	}
	
	public void display() {
		System.out.println("Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]");
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@PostConstruct
	public void postCon() {
		// called before afterPropertiesSet, custom init method
		System.out.println("Bean - Post Construct!");
	}
	
	@PreDestroy
	public void preDestroy() {
		//
		System.out.println("Bean - preDestroy!");
	}
	
	public void afterPropertiesSet() throws Exception {
		System.out.println("Bean - afterPropertiesSet!");
	}
	
	public void destroy() throws Exception {
		System.out.println("Bean - Destroy!");
	}
}
