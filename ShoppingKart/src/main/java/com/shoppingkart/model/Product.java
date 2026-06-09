package com.shoppingkart.model;

import javax.persistence.*;

/**
 * Entity representing a Product.
 * Maps to the "product" table in the database.
 */
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "product_name", nullable = false, length = 150)
    private String productName;

    @Column(name = "category", nullable = false, length = 100)
    private String category;

    // ===== Constructors =====

    public Product() {
    }

    public Product(String productName, String category) {
        this.productName = productName;
        this.category = category;
    }

    // ===== Getters & Setters =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", productName='" + productName + "', category='" + category + "'}";
    }
}
