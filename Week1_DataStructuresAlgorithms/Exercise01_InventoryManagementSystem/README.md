# Exercise 1: Inventory Management System

**Analysis:**
- HashMap chosen: O(1) add / update / delete by productId. Enables fast lookup for warehouse-scale data.
- ArrayList alternative: O(n) search, O(1) amortized add, O(n) delete - only preferable when iteration order matters.
- Optimizations: keep an index-by-name (TreeMap) for range queries; add TTL cache for hot products.
