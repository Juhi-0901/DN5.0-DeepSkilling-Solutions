package com.deepskilling.search;

import java.util.Arrays;

public class SearchDemo {
    public static void main(String[] args) {
        Product[] catalog = {
                new Product("P4", "Watch",    "Wearable"),
                new Product("P1", "Laptop",   "Electronics"),
                new Product("P3", "Keyboard", "Electronics"),
                new Product("P2", "Mouse",    "Electronics"),
                new Product("P5", "Headset",  "Audio"),
        };

        System.out.println("Linear search for 'Mouse': " + SearchAlgorithms.linearSearch(catalog, "Mouse"));

        Product[] sorted = catalog.clone();
        Arrays.sort(sorted);
        System.out.println("Sorted catalogue: " + Arrays.toString(sorted));
        System.out.println("Binary search for 'Mouse': " + SearchAlgorithms.binarySearch(sorted, "Mouse"));
        System.out.println("Binary search for 'X-Ray': " + SearchAlgorithms.binarySearch(sorted, "X-Ray"));
    }
}
