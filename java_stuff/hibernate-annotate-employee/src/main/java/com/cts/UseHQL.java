package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.cts.persistence.HibernateUtil;

public class UseHQL {
    public static void use() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Employee";
            Query<Employee> query = session.createQuery(hql, Employee.class);
            List<Employee> emps = query.list();
            for (Employee e : emps) {
                System.out.println(e);
            }
            int eId = 3;
            hql = "from Employee where id = :eId";
            query = session.createQuery(hql, Employee.class);
            query.setParameter("eId", eId);
            Employee emp = query.uniqueResult();
            System.out.println(emp);
            
            eId = 11;
            double eSal = 55000.00;
            hql = "from Employee where id = :eId and salary = :eSalary";
            query = session.createQuery(hql, Employee.class);
            query.setParameter("eId", eId);
            query.setParameter("eSalary", eSal);
            emp = query.uniqueResult();
            System.out.println(emp);
        }
//        finally {
//			HibernateUtil.shutdown();
//		}
    }
}
