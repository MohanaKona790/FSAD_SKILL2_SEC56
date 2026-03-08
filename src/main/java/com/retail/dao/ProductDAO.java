package com.retail.dao;

import com.retail.entity.Product;
import com.retail.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProductDAO {

    // ─── CREATE ─────────────────────────────────────────────────────
    public void insertProduct(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(product);
            tx.commit();
            System.out.println("✅ Product inserted: " + product.getName() + " | ID: " + product.getId());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Insert failed: " + e.getMessage());
        }
    }

    // ─── READ (by ID) ────────────────────────────────────────────────
    public Product getProductById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product product = session.get(Product.class, id);
            if (product != null) {
                System.out.println("✅ Product found: " + product);
            } else {
                System.out.println("⚠️  No product found with ID: " + id);
            }
            return product;
        } catch (Exception e) {
            System.err.println("❌ Retrieve failed: " + e.getMessage());
            return null;
        }
    }

    // ─── READ ALL ────────────────────────────────────────────────────
    public List<Product> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Product> products = session.createQuery("FROM Product", Product.class).list();
            System.out.println("✅ Total products found: " + products.size());
            products.forEach(System.out::println);
            return products;
        } catch (Exception e) {
            System.err.println("❌ Retrieve all failed: " + e.getMessage());
            return null;
        }
    }

    // ─── UPDATE ──────────────────────────────────────────────────────
    public void updateProduct(int id, double newPrice, int newQuantity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setPrice(newPrice);
                product.setQuantity(newQuantity);
                session.merge(product);
                tx.commit();
                System.out.println("✅ Product updated | ID: " + id + " | New Price: $" + newPrice + " | New Qty: " + newQuantity);
            } else {
                System.out.println("⚠️  Product not found for update. ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Update failed: " + e.getMessage());
        }
    }

    // ─── DELETE ──────────────────────────────────────────────────────
    public void deleteProduct(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                session.remove(product);
                tx.commit();
                System.out.println("✅ Product deleted | ID: " + id + " | Name: " + product.getName());
            } else {
                System.out.println("⚠️  Product not found for deletion. ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Delete failed: " + e.getMessage());
        }
    }
}
