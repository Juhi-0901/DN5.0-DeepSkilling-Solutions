package com.deepskilling.product.controller;
import com.deepskilling.product.model.Product;
import com.deepskilling.product.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repo;
    public ProductController(ProductRepository repo) { this.repo = repo; }
    @GetMapping public List<Product> all() { return repo.findAll(); }
    @GetMapping("/{id}") public ResponseEntity<Product> byId(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PostMapping public Product create(@RequestBody Product p) { return repo.save(p); }
}
