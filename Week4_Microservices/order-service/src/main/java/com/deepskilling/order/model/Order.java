package com.deepskilling.order.model;

import jakarta.persistence.*;

@Entity @Table(name="orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String product;
    private int quantity;
    private double amount;

    public Order() {}
    public Order(Long userId, String product, int quantity, double amount) {
        this.userId = userId; this.product = product; this.quantity = quantity; this.amount = amount;
    }
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getAmount() { return amount; }
    public void setUserId(Long u) { this.userId = u; }
    public void setProduct(String p) { this.product = p; }
    public void setQuantity(int q) { this.quantity = q; }
    public void setAmount(double a) { this.amount = a; }
}
