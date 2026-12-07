package com.cts;

import com.cts.model.Employee;
import com.cts.repo.EmployeeDAO;
import com.cts.repo.EmployeeDAOImpl;
import com.cts.service.EmployeeService;

public class UseEmployee {

	public static void main(String[] args) {
		EmployeeDAO empRepo = new EmployeeDAOImpl();
		EmployeeService empServ = new EmployeeService(empRepo);
		
		Employee e1 = new Employee(1l, "Dio Brando", "Trainee", 1000.0);
		Employee e2 = new Employee(2l, "Lisa Lisa", "Supervisor", 10000.0);
		
		empServ.saveEmployee(e1);
		empServ.saveEmployee(e2);
		
		for (Employee e : empServ.getAllEmployees()) {
			System.out.println(e);
		}
	}

}
