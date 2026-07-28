package com.deepskilling.sort;

public class Sorters {
    // Bubble sort - descending by total price - O(n^2)
    public static void bubbleSortDesc(Order[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j].getTotalPrice() < a[j + 1].getTotalPrice()) {
                    Order tmp = a[j]; a[j] = a[j+1]; a[j+1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted
        }
    }

    // Quick sort - descending by total price - O(n log n) avg
    public static void quickSortDesc(Order[] a) { quickSort(a, 0, a.length - 1); }
    private static void quickSort(Order[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }
    private static int partition(Order[] a, int lo, int hi) {
        double pivot = a[hi].getTotalPrice();
        int i = lo - 1;
        for (int j = lo; j < hi; j++) {
            if (a[j].getTotalPrice() > pivot) { i++; Order t = a[i]; a[i] = a[j]; a[j] = t; }
        }
        Order t = a[i + 1]; a[i + 1] = a[hi]; a[hi] = t;
        return i + 1;
    }
}
