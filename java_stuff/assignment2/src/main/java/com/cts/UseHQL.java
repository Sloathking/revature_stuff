package com.cts;

import java.util.List;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseHQL {

	public static void use() {
		try (Session session = HibernateUtil.getSessionFactory().openSession())
		{
			System.out.println("HQL usage");
			System.out.println();
			
			// 1. Display All Employees
			System.out.println("Display All Employees");
			List<Employee> all = session.createQuery("FROM Employee", Employee.class).getResultList();
			System.out.println(all);
			
			// 2. Find Employees by Salary > 40000
			System.out.println("Find Employees by Salary");
			List<Employee> highPaid = session.createQuery(
					"FROM Employee e WHERE e.salary > :sal", Employee.class)
					.setParameter("sal", 40000.00)
					.getResultList();
			System.out.println(highPaid);
			
			// 3. Find Employee by First Name = 'Rahul'
			System.out.println("Find Employee by FIrst Name");
			List<Employee> rahul = session.createQuery(
					"FROM Employee e WHERE e.firstName = :name", Employee.class)
					.setParameter("name", "Rahul")
					.getResultList();
			System.out.println(rahul);
			
			// 4. Sort Employees by salary descending
			System.out.println("Sort Employees");
			List<Employee> sorted = session.createQuery(
					"FROM Employee e ORDER BY e.salary DESC", Employee.class)
					.getResultList();
			System.out.println(sorted);
			
			// 5. Salary Aggregation (max, min, average)
			System.out.println("Salary Aggregation");
			Object[] agg = session.createQuery(
					"SELECT MAX(e.salary), MIN(e.salary), AVG(e.salary) FROM Employee e", Object[].class)
					.getSingleResult();
			System.out.println(agg);
		}
	}
	
}
