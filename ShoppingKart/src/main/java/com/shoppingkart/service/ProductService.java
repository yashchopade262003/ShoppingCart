package com.shoppingkart.service;

import com.shoppingkart.dao.ProductDAO;
import com.shoppingkart.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;

/**
 * Service layer for Product business logic.
 * Sits between the Servlet layer and the DAO layer.
 */
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final ProductDAO productDAO = new ProductDAO();

    /**
     * Adds a new product after validation.
     *
     * @return true if saved successfully
     */
    public boolean addProduct(String productName, String category) {
        if (isNullOrEmpty(productName, category)) {
            logger.warn("Add product failed: name or category is empty.");
            return false;
        }
        Product product = new Product(productName.trim(), category.trim());
        return productDAO.save(product);
    }

    /**
     * Returns all products in the system.
     */
    public List<Product> getAllProducts() {
        List<Product> products = productDAO.findAll();
        if (products == null) return Collections.emptyList();
        return products;
    }

    /**
     * Finds a product by ID.
     *
     * @return the Product, or null if not found
     */
    public Product getProductById(String idStr) {
        if (isNullOrEmpty(idStr)) return null;
        try {
            int id = Integer.parseInt(idStr.trim());
            return productDAO.findById(id);
        } catch (NumberFormatException e) {
            logger.warn("Invalid product ID: '{}'", idStr);
            return null;
        }
    }

    /**
     * Updates an existing product's name and category.
     *
     * @return true if updated successfully
     */
    public boolean updateProduct(String idStr, String productName, String category) {
        if (isNullOrEmpty(idStr, productName, category)) return false;
        try {
            int id = Integer.parseInt(idStr.trim());
            Product product = productDAO.findById(id);
            if (product == null) {
                logger.warn("Update failed: no product found with id '{}'", id);
                return false;
            }
            product.setProductName(productName.trim());
            product.setCategory(category.trim());
            return productDAO.update(product);
        } catch (NumberFormatException e) {
            logger.warn("Invalid product ID for update: '{}'", idStr);
            return false;
        }
    }

    /**
     * Deletes a product by ID.
     *
     * @return true if deleted successfully
     */
    public boolean deleteProduct(String idStr) {
        if (isNullOrEmpty(idStr)) return false;
        try {
            int id = Integer.parseInt(idStr.trim());
            return productDAO.deleteById(id);
        } catch (NumberFormatException e) {
            logger.warn("Invalid product ID for delete: '{}'", idStr);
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
