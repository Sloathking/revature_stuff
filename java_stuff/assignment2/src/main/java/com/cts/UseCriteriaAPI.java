package com.cts;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseCriteriaAPI {

	public static void use() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			System.out.println("Criteria API");
			System.out.println();
			
			CriteriaBuilder cb = session.getCriteriaBuilder();

			// 1. Display All Employees
			System.out.println("Display All Employees");
			CriteriaQuery<Employee> cq1 = cb.createQuery(Employee.class);
			Root<Employee> root1 = cq1.from(Employee.class);
			cq1.select(root1);
			List<Employee> all = session.createQuery(cq1).getResultList();
			System.out.println(all);

			// 2. Find High-Paid Employees (salary > 50000)
			System.out.println("Find High-Paid Employees");
			CriteriaQuery<Employee> cq2 = cb.createQuery(Employee.class);
			Root<Employee> root2 = cq2.from(Employee.class);
			cq2.select(root2).where(cb.gt(root2.get("salary"), 50000));
			List<Employee> highPaid = session.createQuery(cq2).getResultList();
			System.out.println(highPaid);

			// 3. Find Employees by Name (firstName = 'Priya')
			System.out.println("Find Employees by Name");
			CriteriaQuery<Employee> cq3 = cb.createQuery(Employee.class);
			Root<Employee> root3 = cq3.from(Employee.class);
			cq3.select(root3).where(cb.equal(root3.get("firstName"), "Priya"));
			List<Employee> priya = session.createQuery(cq3).getResultList();
			System.out.println(priya);

			// 4. Sort Employees by salary descending
			System.out.println("Sort Employees");
			CriteriaQuery<Employee> cq4 = cb.createQuery(Employee.class);
			Root<Employee> root4 = cq4.from(Employee.class);
			cq4.select(root4).orderBy(cb.desc(root4.get("salary")));
			List<Employee> sorted = session.createQuery(cq4).getResultList();
			System.out.println(sorted);

			// 5. Salary Aggregation (average salary)
			System.out.println("Salary Aggregation");
			CriteriaQuery<Double> cq5 = cb.createQuery(Double.class);
			Root<Employee> root5 = cq5.from(Employee.class);
			cq5.select(cb.avg(root5.get("salary")));
			Double avgSalary = session.createQuery(cq5).getSingleResult();
			System.out.println(avgSalary);
		}
	}
}
