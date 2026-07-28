package com.deepskilling.inventory;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Inventory backed by HashMap for O(1) point-access operations.
 * Complexity:
 *   add    - O(1)
 *   update - O(1) (looked up by id)
 *   delete - O(1)
 *   list   - O(n)
 */
public class Inventory {
    private final Map<String, Product> products = new HashMap<>();

    public void add(Product p) {
        if (p == null) throw new IllegalArgumentException("null product");
        if (products.containsKey(p.getProductId()))
            throw new IllegalStateException("Duplicate id: " + p.getProductId());
        products.put(p.getProductId(), p);
    }

    public void update(String id, int quantity, double price) {
        Product existing = products.get(id);
        if (existing == null) throw new IllegalArgumentException("Not found: " + id);
        existing.setQuantity(quantity);
        existing.setPrice(price);
    }

    public void delete(String id) {
        if (products.remove(id) == null)
            throw new IllegalArgumentException("Not found: " + id);
    }

    public Product get(String id) { return products.get(id); }
    public Collection<Product> all() { return products.values(); }
    public int size() { return products.size(); }
}
