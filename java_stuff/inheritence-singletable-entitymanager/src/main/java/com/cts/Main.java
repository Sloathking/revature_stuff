package com.cts;

import java.math.BigDecimal;

import com.cts.entity.Employee;
import com.cts.entity.Person;
import com.cts.entity.Student;
import com.cts.util.JPAUtil;

import jakarta.persistence.EntityManager;

public class Main {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();

        Person p = new Person();
        p.setName("Dio Brando");
        p.setGender("Vampire");

        Employee e = new Employee(15000.00, "Management", BigDecimal.TEN, "db@email.com");
        e.setName("Jonathen Joestar");
        e.setGender("Dude");

        Student s = new Student("A School", 235.0f, "CompSci");
        s.setName("Lisa Lisa");
        s.setGender("Woman");

        em.getTransaction().begin();
        em.persist(p);
        em.persist(e);
        em.persist(s);
        em.getTransaction().commit();

        em.close();
        JPAUtil.shutdown();
    }
}