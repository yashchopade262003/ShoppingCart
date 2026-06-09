package com.shoppingkart.servlet.customer;

import com.shoppingkart.model.Customer;
import com.shoppingkart.model.Product;
import com.shoppingkart.service.ProductService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * Serves the customer home/shop page — protected by session check.
 * Loads all available products so the customer can browse them.
 */
@WebServlet("/customer/home")
public class CustomerHomeServlet extends HttpServlet {

    private final ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInCustomer") == null) {
            resp.sendRedirect(req.getContextPath() + "/customer-signin.jsp");
            return;
        }

        Customer customer = (Customer) session.getAttribute("loggedInCustomer");
        List<Product> products = productService.getAllProducts();

        req.setAttribute("customer", customer);
        req.setAttribute("products", products);
        req.getRequestDispatcher("/customer-home.jsp").forward(req, resp);
    }
}
