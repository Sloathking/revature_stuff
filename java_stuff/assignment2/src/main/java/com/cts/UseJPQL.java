package com.cts;

import java.util.List;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseJPQL {

	public static void use() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
//			EntityManager em = ...; // your EntityManager
			System.out.println("JPQL");
			System.out.println();
			
			// 1. Display All Employees
			System.out.println("Display All Employees");
			List<Employee> all = session.createQuery("SELECT e FROM Employee e", Employee.class)
			    .getResultList();
			System.out.println(all);

			// 2. Find Employees by Salary Range (30000 to 60000)
			System.out.println("Find Employees by Salary Range");
			List<Employee> range = session.createQuery(
			        "SELECT e FROM Employee e WHERE e.salary BETWEEN :min AND :max", Employee.class)
			    .setParameter("min", 30000.0)
			    .setParameter("max", 60000.0)
			    .getResultList();
			System.out.println(range);

			// 3. Search by Name (first name starts with 'A')
			System.out.println("Search by Name");
			List<Employee> startsWithA = session.createQuery(
			        "SELECT e FROM Employee e WHERE e.firstName LIKE :prefix", Employee.class)
			    .setParameter("prefix", "A%")
			    .getResultList();
			System.out.println(startsWithA);

			// 4. Count Employees
			System.out.println("Count Employees");
			Long count = session.createQuery(
			        "SELECT COUNT(e) FROM Employee e", Long.class)
			    .getSingleResult();
			System.out.println(count);

			// 5. Retrieve Specific Columns (first name and salary)
			System.out.println("Retrieve Specific Columns");
			List<Object[]> rows = session.createQuery(
			        "SELECT e.firstName, e.salary FROM Employee e", Object[].class)
			    .getResultList();
			System.out.println(rows);
		}
	}
}
