package com.deepskilling.product.repository;
import com.deepskilling.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, Long> {}
