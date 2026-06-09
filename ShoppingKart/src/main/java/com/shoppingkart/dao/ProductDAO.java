package com.shoppingkart.dao;

import java.util.Collections;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.shoppingkart.model.Product;
import com.shoppingkart.util.JPAUtil;

public class ProductDAO {

    private static final Logger logger = LoggerFactory.getLogger(ProductDAO.class);

    public boolean save(Product product) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(product);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error saving product", e);
            return false;
        } finally {
            em.close();
        }
    }

    public List<Product> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Product> query =
                    em.createQuery("SELECT p FROM Product p ORDER BY p.id", Product.class);
            return query.getResultList();
        } catch (Exception e) {
            logger.error("Error fetching products", e);
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }

    public Product findById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Product.class, id);
        } finally {
            em.close();
        }
    }

    public boolean update(Product product) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(product);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error updating product", e);
            return false;
        } finally {
            em.close();
        }
    }

    public boolean deleteById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            Product product = em.find(Product.class, id);
            if (product != null) {
                em.remove(product);
                em.getTransaction().commit();
                return true;
            }

            em.getTransaction().rollback();
            return false;

        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error deleting product", e);
            return false;
        } finally {
            em.close();
        }
    }
}