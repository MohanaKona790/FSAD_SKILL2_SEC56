package com.retail.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    // ID Generation Strategy: AUTO (can change to IDENTITY or SEQUENCE)
    // AUTO   -> Hibernate picks strategy automatically
    // IDENTITY -> DB auto-increment (MySQL/PostgreSQL)
    // SEQUENCE -> Uses DB sequence object (PostgreSQL/Oracle)

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)  // Change to IDENTITY or SEQUENCE to observe difference
    @Column(name = "product_id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    // Constructors
    public Product() {}

    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "\n[Product]" +
               "\n  ID          : " + id +
               "\n  Name        : " + name +
               "\n  Description : " + description +
               "\n  Price       : $" + price +
               "\n  Quantity    : " + quantity;
    }
}
