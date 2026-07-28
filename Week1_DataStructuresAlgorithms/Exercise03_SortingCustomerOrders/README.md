# Exercise 3: Sorting Customer Orders

- **Bubble Sort:** O(n^2), stable, in-place. Great for small / almost-sorted inputs.
- **Quick Sort:** O(n log n) average, O(n^2) worst-case (unbalanced pivots), in-place. Faster in practice on cache-friendly modern hardware.

Prefer QuickSort in production; use Java's `Arrays.sort` (introspective sort) for a hardened equivalent.
