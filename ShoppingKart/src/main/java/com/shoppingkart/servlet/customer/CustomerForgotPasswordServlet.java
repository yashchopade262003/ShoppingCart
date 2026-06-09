package com.shoppingkart.servlet.customer;

import com.shoppingkart.model.Customer;
import com.shoppingkart.service.CustomerService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles customer forgot-password flow.
 * Step 1: verify mobile number  → /customer/forgot
 * Step 2: set new password      → /customer/reset-password
 */
@WebServlet(urlPatterns = {"/customer/forgot", "/customer/reset-password"})
public class CustomerForgotPasswordServlet extends HttpServlet {

    private final CustomerService customerService = new CustomerService();

    // ── Step 1: verify mobile number ──────────────────────────────────────────

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getServletPath();

        if ("/customer/forgot".equals(action)) {
            handleForgot(req, resp);
        } else if ("/customer/reset-password".equals(action)) {
            handleReset(req, resp);
        }
    }

    private void handleForgot(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String mobno = req.getParameter("mobno");
        Customer customer = customerService.findCustomerByMobno(mobno);

        if (customer != null) {
            // Pass mobno to the reset form via session so it can't be tampered with via URL
            req.getSession(true).setAttribute("resetMobno", mobno);
            req.getRequestDispatcher("/customer-update-password.jsp")
               .forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "No account found with that mobile number.");
            req.getRequestDispatcher("/customer-forgot.jsp")
               .forward(req, resp);
        }
    }

    // ── Step 2: apply the new password ────────────────────────────────────────

    private void handleReset(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String mobno    = (String) req.getSession().getAttribute("resetMobno");
        String password = req.getParameter("pass");

        boolean success = customerService.resetPassword(mobno, password);

        if (success) {
            req.getSession().removeAttribute("resetMobno");
            req.setAttribute("message", "Password updated successfully!");
            req.getRequestDispatcher("/customer-reset-success.jsp")
               .forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "Could not update password. Please try again.");
            req.getRequestDispatcher("/customer-update-password.jsp")
               .forward(req, resp);
        }
    }
}
