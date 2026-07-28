package com.deepskilling.sort;

import java.util.Arrays;

public class SortDemo {
    public static void main(String[] args) {
        Order[] orders = {
                new Order("O1", "Amit",   450.00),
                new Order("O2", "Priya", 1250.00),
                new Order("O3", "Karan",  899.99),
                new Order("O4", "Divya", 2099.50),
                new Order("O5", "Rahul",  199.00),
        };

        Order[] bubbleCopy = orders.clone();
        Sorters.bubbleSortDesc(bubbleCopy);
        System.out.println("Bubble sorted (desc): " + Arrays.toString(bubbleCopy));

        Order[] quickCopy = orders.clone();
        Sorters.quickSortDesc(quickCopy);
        System.out.println("Quick sorted  (desc): " + Arrays.toString(quickCopy));
    }
}
