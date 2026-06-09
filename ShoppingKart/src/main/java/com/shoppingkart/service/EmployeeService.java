package com.shoppingkart.service;

import com.shoppingkart.dao.EmployeeDAO;
import com.shoppingkart.model.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service layer for Employee business logic.
 * Sits between the Servlet layer and the DAO layer.
 */
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    /**
     * Registers a new employee after basic validation.
     *
     * @return true if registration succeeded
     */
    public boolean registerEmployee(String name, String mobnoStr, String designation,
                                     String salaryStr, String email, String password) {
        if (isNullOrEmpty(name, mobnoStr, designation, salaryStr, email, password)) {
            logger.warn("Employee registration failed: one or more fields are empty.");
            return false;
        }

        long mobno;
        double salary;
        try {
            mobno  = Long.parseLong(mobnoStr.trim());
            salary = Double.parseDouble(salaryStr.trim());
        } catch (NumberFormatException e) {
            logger.warn("Employee registration failed: invalid number format.");
            return false;
        }

        Employee employee = new Employee(name.trim(), mobno, designation.trim(),
                salary, email.trim(), password);
        return employeeDAO.save(employee);
    }

    /**
     * Authenticates an employee login.
     *
     * @return the authenticated Employee, or null if authentication fails
     */
    public Employee login(String name, String password) {
        if (isNullOrEmpty(name, password)) return null;
        return employeeDAO.findByNameAndPassword(name.trim(), password);
    }

    /**
     * Looks up an employee by mobile number (for password reset flow).
     *
     * @return the Employee if found, else null
     */
    public Employee findEmployeeByMobno(String mobnoStr) {
        if (isNullOrEmpty(mobnoStr)) return null;
        try {
            long mobno = Long.parseLong(mobnoStr.trim());
            return employeeDAO.findByMobno(mobno);
        } catch (NumberFormatException e) {
            logger.warn("Invalid mobile number for employee lookup: '{}'", mobnoStr);
            return null;
        }
    }

    /**
     * Resets the password for an employee identified by mobile number.
     *
     * @return true if the update succeeded
     */
    public boolean resetPassword(String mobnoStr, String newPassword) {
        if (isNullOrEmpty(mobnoStr, newPassword)) return false;
        try {
            long mobno = Long.parseLong(mobnoStr.trim());
            return employeeDAO.updatePassword(mobno, newPassword);
        } catch (NumberFormatException e) {
            logger.warn("Invalid mobile number during employee password reset: '{}'", mobnoStr);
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
