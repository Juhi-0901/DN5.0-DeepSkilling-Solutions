package com.deepskilling.product.model;
import jakarta.persistence.*;

@Entity @Table(name="products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    public Product() {}
    public Product(String n, Double p) { this.name = n; this.price = p; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
    public void setName(String s) { this.name = s; }
    public void setPrice(Double p) { this.price = p; }
}
