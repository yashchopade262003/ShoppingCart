package com.shoppingkart.dao;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.shoppingkart.model.Employee;
import com.shoppingkart.util.JPAUtil;

public class EmployeeDAO {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeDAO.class);

    public boolean save(Employee employee) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employee);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error saving employee", e);
            return false;
        } finally {
            em.close();
        }
    }

    public Employee findByNameAndPassword(String name, String password) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Employee> query = em.createQuery(
                    "SELECT e FROM Employee e WHERE e.name = :n AND e.password = :p",
                    Employee.class
            );
            query.setParameter("n", name);
            query.setParameter("p", password);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    public Employee findByMobno(long mobno) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Employee> query = em.createQuery(
                    "SELECT e FROM Employee e WHERE e.mobno = :m",
                    Employee.class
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
                    "UPDATE Employee e SET e.password = :p WHERE e.mobno = :m"
            )
            .setParameter("p", newPassword)
            .setParameter("m", mobno)
            .executeUpdate();

            em.getTransaction().commit();
            return updated > 0;

        } catch (Exception e) {
            em.getTransaction().rollback();
            logger.error("Error updating employee password", e);
            return false;
        } finally {
            em.close();
        }
    }
}