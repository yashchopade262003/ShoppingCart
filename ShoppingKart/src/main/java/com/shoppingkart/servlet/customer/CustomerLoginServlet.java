package com.shoppingkart.servlet.customer;

import com.shoppingkart.model.Customer;
import com.shoppingkart.service.CustomerService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Handles customer login (POST from custermersignin.jsp).
 */
@WebServlet("/customer/login")
public class CustomerLoginServlet extends HttpServlet {

    private final CustomerService customerService = new CustomerService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("pass");

        Customer customer = customerService.login(username, password);

        if (customer != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("loggedInCustomer", customer);
            session.setAttribute("customerName", customer.getName());
            resp.sendRedirect(req.getContextPath() + "/customer/home");
        } else {
            req.setAttribute("errorMessage", "Invalid username or password.");
            req.getRequestDispatcher("/customer-signin.jsp")
               .forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/customer-signin.jsp");
    }
}
