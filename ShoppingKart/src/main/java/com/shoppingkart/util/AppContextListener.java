package com.shoppingkart.util;

import javax.persistence.EntityManagerFactory;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Manages JPA EntityManagerFactory lifecycle with the web application.
 */
@WebListener
public class AppContextListener implements ServletContextListener {

    private static EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Initialize EntityManagerFactory at startup
        emf = JPAUtil.getEntityManager().getEntityManagerFactory();
        System.out.println("JPA EntityManagerFactory initialized successfully.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Close EntityManagerFactory on shutdown
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("JPA EntityManagerFactory closed.");
        }
    }
}