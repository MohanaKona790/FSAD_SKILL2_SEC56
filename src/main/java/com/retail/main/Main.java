package com.retail.main;

import com.retail.dao.ProductDAO;
import com.retail.entity.Product;
import com.retail.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        System.out.println("\n========================================");
        System.out.println("   RETAIL INVENTORY - HIBERNATE CRUD   ");
        System.out.println("========================================\n");

        // ─── CREATE: Insert Multiple Products ───────────────────────
        System.out.println("--- INSERT PRODUCTS ---");
        dao.insertProduct(new Product("Laptop",       "Dell Inspiron 15",         75000.00, 10));
        dao.insertProduct(new Product("Mouse",        "Wireless Optical Mouse",     599.00, 50));
        dao.insertProduct(new Product("Keyboard",     "Mechanical RGB Keyboard",   1999.00, 30));
        dao.insertProduct(new Product("Monitor",      "24-inch Full HD Display",  15000.00,  8));
        dao.insertProduct(new Product("USB Hub",      "7-Port USB 3.0 Hub",         999.00, 25));

        // ─── READ: Get Product by ID ─────────────────────────────────
        System.out.println("\n--- GET PRODUCT BY ID (ID=1) ---");
        dao.getProductById(1);

        // ─── READ ALL: Get All Products ──────────────────────────────
        System.out.println("\n--- GET ALL PRODUCTS ---");
        dao.getAllProducts();

        // ─── UPDATE: Change Price & Quantity ─────────────────────────
        System.out.println("\n--- UPDATE PRODUCT (ID=2) ---");
        dao.updateProduct(2, 799.00, 45);

        // ─── DELETE: Remove Discontinued Product ─────────────────────
        System.out.println("\n--- DELETE PRODUCT (ID=5) ---");
        dao.deleteProduct(5);

        // ─── Final State ──────────────────────────────────────────────
        System.out.println("\n--- FINAL PRODUCT LIST ---");
        dao.getAllProducts();

        System.out.println("\n========================================");
        System.out.println("         ALL CRUD OPERATIONS DONE      ");
        System.out.println("========================================\n");

        HibernateUtil.shutdown();
    }
}
