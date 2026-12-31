package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cts.persistence.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        // createEmployee();
//        getAllEmployees();
        // getEmployeeById(1);
        // updateEmployeeById(3);
        // getEmployeeById(1);
        // deleteEmployeeById(2);
        // getAllEmployees();
//         UseHQL.use();
//    	UseCriteriaAPI.use();
//    	UseNativeQuery.insert();
    	UseNativeQuery.get();
    }

    public static void createEmployee() {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            transaction = session.beginTransaction();
    
            Employee emp1 = new Employee("Brett", "Walton", 90000);
    
            session.persist(emp1);
            transaction.commit();
    
            System.out.println("Employee inserted successfully!");
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();
        }
    }

    public static List<Employee> getAllEmployees() {
        List<Employee> employees = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            employees = session.createQuery("from Employee", Employee.class).list();
            for (Employee e : employees) {
                System.out.println(e);
            }
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return employees;
    }

    public static Employee getEmployeeById(int id) {
        Employee employee = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            employee = session.get(Employee.class, id);
            System.out.println(employee);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return employee;
    }

    public static void updateEmployeeById(int id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            transaction = session.beginTransaction();
            Employee emp = session.get(Employee.class, id);

            emp.setFirstName("Dio");
            emp.setLastName("Brando");
            emp.setSalary(55000.0);

            transaction.commit();

            System.out.println("Employee updated!");
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();
            System.out.println(e.getMessage());
        }
    }

    public static void deleteEmployeeById(int id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            transaction = session.beginTransaction();

            Employee emp = session.get(Employee.class, id);
            session.remove(emp);

            transaction.commit();

            System.out.println("Employee deleted!");
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();
            System.out.println(e.getMessage());
        }
    }
}