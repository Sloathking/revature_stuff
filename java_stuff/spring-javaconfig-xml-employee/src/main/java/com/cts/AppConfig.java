package com.cts;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cts.beans.Department;
import com.cts.beans.Employee;

@Configuration
public class AppConfig {
	
	@Bean
	public Employee emp1() {
		return new Employee(1, "Dio Brando", 21500.00);
	}
	@Bean
	public Employee emp2() {
		return new Employee(2, "Jonathen Joestar", 11500.00);
	}
	@Bean
	public Employee emp3() {
		return new Employee(3, "Lisa Lias", 25500.00);
	}
	
	@Bean
	public Department dept1() {
		Department dept = new Department();
		
		dept.setId(1);
		dept.setName("IT");
		dept.setEmployees(Arrays.asList(emp1(), emp2(), emp3()));
		
		return dept;
	}
}
