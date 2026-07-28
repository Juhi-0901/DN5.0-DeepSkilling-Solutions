package com.deepskilling.inventory;

public class Product {
    private final String productId;
    private String productName;
    private int quantity;
    private double price;

    public Product(String productId, String productName, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public void setProductName(String n) { this.productName = n; }
    public void setQuantity(int q) { this.quantity = q; }
    public void setPrice(double p) { this.price = p; }
    @Override
    public String toString() {
        return String.format("Product{id=%s, name=%s, qty=%d, price=%.2f}", productId, productName, quantity, price);
    }
}
