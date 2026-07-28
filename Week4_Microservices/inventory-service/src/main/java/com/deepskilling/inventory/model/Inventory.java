package com.deepskilling.inventory.model;
import jakarta.persistence.*;

@Entity @Table(name="inventory")
public class Inventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private int stock;

    public Inventory() {}
    public Inventory(Long productId, int stock) { this.productId = productId; this.stock = stock; }
    public Long getId() { return id; }
    public Long getProductId() { return productId; }
    public int getStock() { return stock; }
    public void setProductId(Long p) { this.productId = p; }
    public void setStock(int s) { this.stock = s; }
}
