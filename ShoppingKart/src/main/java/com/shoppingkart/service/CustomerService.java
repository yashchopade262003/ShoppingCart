package com.shoppingkart.service;

import com.shoppingkart.dao.CustomerDAO;
import com.shoppingkart.model.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service layer for Customer business logic.
 * Sits between the Servlet layer and the DAO layer.
 */
public class CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);

    private final CustomerDAO customerDAO = new CustomerDAO();

    /**
     * Registers a new customer after basic validation.
     *
     * @return true if registration succeeded
     */
    public boolean registerCustomer(String name, String mobnoStr, String email,
                                     String username, String password) {
        if (isNullOrEmpty(name, mobnoStr, email, username, password)) {
            logger.warn("Registration failed: one or more fields are empty.");
            return false;
        }

        long mobno;
        try {
            mobno = Long.parseLong(mobnoStr.trim());
        } catch (NumberFormatException e) {
            logger.warn("Registration failed: invalid mobile number '{}'", mobnoStr);
            return false;
        }

        Customer customer = new Customer(name.trim(), mobno, email.trim(),
                username.trim(), password);
        return customerDAO.save(customer);
    }

    /**
     * Authenticates a customer login.
     *
     * @return the authenticated Customer, or null if authentication fails
     */
    public Customer login(String username, String password) {
        if (isNullOrEmpty(username, password)) {
            return null;
        }
        return customerDAO.findByUsernameAndPassword(username.trim(), password);
    }

    /**
     * Initiates a password reset by verifying the mobile number exists.
     *
     * @return the Customer if found, else null
     */
    public Customer findCustomerByMobno(String mobnoStr) {
        if (isNullOrEmpty(mobnoStr)) return null;
        try {
            long mobno = Long.parseLong(mobnoStr.trim());
            return customerDAO.findByMobno(mobno);
        } catch (NumberFormatException e) {
            logger.warn("Invalid mobile number for password reset: '{}'", mobnoStr);
            return null;
        }
    }

    /**
     * Resets the password for a customer identified by mobile number.
     *
     * @return true if the update succeeded
     */
    public boolean resetPassword(String mobnoStr, String newPassword) {
        if (isNullOrEmpty(mobnoStr, newPassword)) return false;
        try {
            long mobno = Long.parseLong(mobnoStr.trim());
            return customerDAO.updatePassword(mobno, newPassword);
        } catch (NumberFormatException e) {
            logger.warn("Invalid mobile number during password reset: '{}'", mobnoStr);
            return false;
        }
    }

    // ===== Private helpers =====

    private boolean isNullOrEmpty(String... values) {
        for (String v : values) {
            if (v == null || v.trim().isEmpty()) return true;
        }
        return false;
    }
}
