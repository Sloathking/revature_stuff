package com.cts.service;

import com.cts.model.Employee;
import com.cts.repo.EmployeeDAO;

public class EmployeeService {
	private final EmployeeDAO empRepo;
	
	public EmployeeService(EmployeeDAO empRepo) {
		this.empRepo = empRepo;
	}
	
	public Employee[] getAllEmployees() {
		return empRepo.findAllEmployees();
	}
	
	public void saveEmployee(Employee emp) {
		empRepo.saveEmployee(emp);
	}
	
	public void deleteEmployee(Employee emp) {
		empRepo.deleteEmployee(emp);
	}
	
}
