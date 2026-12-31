package com.cts;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseCriteriaAPI {
	public static void use() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			CriteriaBuilder cb = session.getCriteriaBuilder();
			
//			CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
//			Root<Employee> root = cq.from(Employee.class);
//			cq.select(root);
//			
//			List<Employee> emps = session.createQuery(cq).getResultList();
//			for (Employee e : emps)
//				System.out.println(e);
//			
//			emps = session.createQuery(cq).setFirstResult(2).setMaxResults(5).getResultList();
//			System.out.println(emps);
//			
//			cq.select(root).orderBy(cb.asc(root.get("salary")));
//			
//			emps = session.createQuery(cq).getResultList();
//			for (Employee e : emps)
//				System.out.println(e);
			
//			CriteriaQuery<String> cq = cb.createQuery(String.class);
//			Root<Employee> root = cq.from(Employee.class);
//			cq.select(root.get("firstName"));
//			List<String> names = session.createQuery(cq).getResultList();
//			for (String n : names)
//				System.out.println(n);
			
			CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
			Root<Employee> root = cq.from(Employee.class);
			Predicate cond = cb.gt(root.get("salary"), 60000);
			cq.select(root).where(cond);
			List<Employee> emps = session.createQuery(cq).getResultList();
			for (Employee e : emps)
				System.out.println(e);
		}
//		finally {
//			HibernateUtil.shutdown();
//		}
	}
}
