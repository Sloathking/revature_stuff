package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import com.cts.persistence.HibernateUtil;

public class UseNativeQuery {
	public static void get() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			String sql = "select * from EMPLOYEE1";
			NativeQuery<Employee> nq = session.createNativeQuery(sql, Employee.class);
			List<Employee> emps = nq.getResultList();
			for (Employee e : emps)
				System.out.println(e);
			session.close();
		}
	}
	
	public static void insert() {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			String sql = "insert into EMPLOYEE1 (salary, first_name, last_name) values (?, ?, ?)";
			transaction = session.beginTransaction();
			NativeQuery<Employee> nq = session.createNativeQuery(sql, Employee.class);
			nq.setParameter(1, 65000);
			nq.setParameter(2, "Jonathen");
			nq.setParameter(3, "Joestar");
			
			int rowsInserted = nq.executeUpdate();
			
			System.out.println("Rows inserted: " + rowsInserted);
			
			transaction.commit();
			session.close();
		}
	}
}
