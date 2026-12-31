package com.cts;

import java.util.List;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseNativeSQL {

	@SuppressWarnings("unchecked")
	public static void use() {
		try (Session session = HibernateUtil.getSessionFactory().openSession())
		{
			System.out.println("Native SQL");
			System.out.println();
			
			// 1. Display All Employees
			System.out.println("Display All Employees");
			List<Employee> all = session.createNativeQuery(
					"SELECT * FROM EMPLOYEE")
					.getResultList();
			System.out.println(all);
			
			// 2. Find High-Paid Employees (salary > 50000)
			System.out.println("Find High-Paid Employees");
			List<Employee> highPaid = session.createNativeQuery(
					"SELECT * FROM EMPLOYEE WHERE salary > 50000")
					.getResultList();
			System.out.println(highPaid);
			
			// 3. Find Employees by Last Name = 'Sharma'
			System.out.println("Find Employees by Last Name");
			List<Employee> sharma = session.createNativeQuery(
					"SELECT * FROM EMPLOYEE WHERE lastName = 'Sharma'")
					.getResultList();
			System.out.println(sharma);
			
			// 4. Sort Employees by salary ascending
			System.out.println("Sort Employees");
			List<Employee> sorted = session.createNativeQuery(
					"SELECT * FROM EMPLOYEE ORDER BY salary ASC")
					.getResultList();
			System.out.println(sorted);
			
			// 5. Salary Aggregation (total, average)
			System.out.println("Salary Aggregation");
			Object[] agg = (Object[]) session.createNativeQuery(
					"SELECT SUM(salary), AVG(salary) FROM EMPLOYEE")
					.getSingleResult();
			System.out.println(agg);
		}
	}

}
