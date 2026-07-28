package com.deepskilling.inventory.controller;

import com.deepskilling.inventory.model.Inventory;
import com.deepskilling.inventory.repository.InventoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryRepository repo;
    public InventoryController(InventoryRepository repo) { this.repo = repo; }
    @GetMapping public List<Inventory> all() { return repo.findAll(); }
    @GetMapping("/product/{productId}") public Inventory byProduct(@PathVariable Long productId) { return repo.findByProductId(productId); }
    @PostMapping public Inventory create(@RequestBody Inventory i) { return repo.save(i); }
}
