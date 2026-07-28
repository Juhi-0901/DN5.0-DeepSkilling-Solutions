package com.deepskilling.search;

public class SearchAlgorithms {

    // O(n)
    public static Product linearSearch(Product[] products, String name) {
        for (Product p : products) {
            if (p.getProductName().equalsIgnoreCase(name)) return p;
        }
        return null;
    }

    // O(log n) - array MUST be sorted by productName
    public static Product binarySearch(Product[] sorted, String name) {
        int lo = 0, hi = sorted.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = sorted[mid].getProductName().compareToIgnoreCase(name);
            if (cmp == 0) return sorted[mid];
            if (cmp < 0) lo = mid + 1;
            else hi = mid - 1;
        }
        return null;
    }
}
