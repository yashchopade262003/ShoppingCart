package com.shoppingkart.servlet.product;

import com.shoppingkart.model.Product;
import com.shoppingkart.service.ProductService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Unified Product Servlet — dispatches on "action" parameter.
 *
 * GET  /product?action=list         → show all products
 * POST /product?action=add          → add new product
 * POST /product?action=update       → update existing product
 * GET  /product?action=delete&id=X  → delete product by id
 */
@WebServlet("/product")
public class ProductServlet extends HttpServlet {

    private final ProductService productService = new ProductService();

    // ── GET requests ──────────────────────────────────────────────────────────

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                listProducts(req, resp);
                break;
            case "delete":
                deleteProduct(req, resp);
                break;
            case "showAdd":
                req.getRequestDispatcher("/product-add-product.jsp")
                   .forward(req, resp);
                break;
            case "showUpdate":
                req.getRequestDispatcher("/product-update-product.jsp")
                   .forward(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/product?action=list");
        }
    }

    // ── POST requests ─────────────────────────────────────────────────────────

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "add":
                addProduct(req, resp);
                break;
            case "update":
                updateProduct(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/product?action=list");
        }
    }

    // ── Handlers ──────────────────────────────────────────────────────────────

    private void listProducts(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Product> products = productService.getAllProducts();
        req.setAttribute("products", products);
        req.getRequestDispatcher("/product-product-list.jsp").forward(req, resp);
    }

    private void addProduct(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String productName = req.getParameter("pname");
        String category    = req.getParameter("category");

        boolean success = productService.addProduct(productName, category);

        if (success) {
            req.setAttribute("message", "Product added successfully!");
        } else {
            req.setAttribute("errorMessage", "Failed to add product. Please check the details.");
        }
        listProducts(req, resp);
    }

    private void updateProduct(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id          = req.getParameter("id");
        String productName = req.getParameter("pname");
        String category    = req.getParameter("cname");

        boolean success = productService.updateProduct(id, productName, category);

        if (success) {
            req.setAttribute("message", "Product updated successfully!");
            listProducts(req, resp);
        } else {
            req.setAttribute("errorMessage", "Update failed. No product found with that ID.");
            req.getRequestDispatcher("/product-update-product.jsp")
               .forward(req, resp);
        }
    }

    private void deleteProduct(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");
        boolean success = productService.deleteProduct(id);

        if (success) {
            req.setAttribute("message", "Product deleted successfully!");
        } else {
            req.setAttribute("errorMessage", "Delete failed. No product found with that ID.");
        }
        listProducts(req, resp);
    }
}
