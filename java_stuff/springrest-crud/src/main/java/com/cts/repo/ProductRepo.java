package com.cts.repo;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.cts.entity.Product;
import com.cts.exception.ResourceNotFoundException;
import com.cts.persistence.HibernateUtil;

@Repository
public class ProductRepo {

	public Product createProduct(Product prod) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = null;
            try {
                transaction = session.beginTransaction();
                session.persist(prod);
                transaction.commit();
                return prod;
            }
            catch (RuntimeException e) {
                if (transaction != null && transaction.isActive())
                    transaction.rollback();
                throw e;
            }
        }
    }

    public List<Product> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Product", Product.class).list();
        }
    }

    public Optional<Product> getProductById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Product.class, id));
        }
    }

    public Product updateProductById(int id, String name, double price) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = null;
            try {
                transaction = session.beginTransaction();
                Product prod = Optional.ofNullable(session.get(Product.class, id))
                        .orElseThrow(() -> new ResourceNotFoundException("The requested product ID is not available: " + id));

                prod.setName(name);
                prod.setPrice(price);
                transaction.commit();
                return prod;
            }
            catch (RuntimeException e) {
                if (transaction != null && transaction.isActive())
                    transaction.rollback();
                throw e;
            }
        }
    }

    public void deleteProductById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = null;
            try {
                transaction = session.beginTransaction();
                Product prod = Optional.ofNullable(session.get(Product.class, id))
                        .orElseThrow(() -> new ResourceNotFoundException("The requested product ID is not available: " + id));

                session.remove(prod);
                transaction.commit();
            }
            catch (RuntimeException e) {
                if (transaction != null && transaction.isActive())
                    transaction.rollback();
                throw e;
            }
        }
    }
}
