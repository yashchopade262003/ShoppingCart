package com.shoppingkart.servlet.customer;

import com.shoppingkart.service.CustomerService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles customer registration (POST from custermersignup.jsp).
 */
@WebServlet("/customer/register")
public class CustomerRegisterServlet extends HttpServlet {

    private final CustomerService customerService = new CustomerService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name     = req.getParameter("name");
        String mobno    = req.getParameter("mobno");
        String email    = req.getParameter("email");
        String username = req.getParameter("username");
        String password = req.getParameter("pass");
        
        System.out.println("enter");

        boolean success = customerService.registerCustomer(name, mobno, email, username, password);

        if (success) {
            req.setAttribute("message", "Registration successful! Please log in.");
            req.getRequestDispatcher("/customer-register-success.jsp")
               .forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "Registration failed. Please check your details and try again.");
            req.getRequestDispatcher("/customer-signup.jsp")
               .forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/customer-signup.jsp");
    }
}
