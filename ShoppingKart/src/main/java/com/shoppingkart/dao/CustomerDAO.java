package com.shoppingkart.dao;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.shoppingkart.model.Customer;
import com.shoppingkart.util.JPAUtil;

public class CustomerDAO {

    private static final Logger logger = LoggerFactory.getLogger(CustomerDAO.class);

    public boolean save(Customer customer) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error saving customer", e);
            return false;
        } finally {
            em.close();
        }
    }

    public Customer findByUsernameAndPassword(String username, String password) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Customer> query = em.createQuery(
                    "SELECT c FROM Customer c WHERE c.username = :u AND c.password = :p",
                    Customer.class
            );
            query.setParameter("u", username);
            query.setParameter("p", password);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    public Customer findByMobno(long mobno) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Customer> query = em.createQuery(
                    "SELECT c FROM Customer c WHERE c.mobno = :m",
                    Customer.class
            );
            query.setParameter("m", mobno);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    public boolean updatePassword(long mobno, String newPassword) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            int updated = em.createQuery(
                    "UPDATE Customer c SET c.password = :p WHERE c.mobno = :m"
            )
            .setParameter("p", newPassword)
            .setParameter("m", mobno)
            .executeUpdate();

            em.getTransaction().commit();
            return updated > 0;

        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error updating password", e);
            return false;
        } finally {
            em.close();
        }
    }
}