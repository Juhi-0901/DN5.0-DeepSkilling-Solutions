package com.deepskilling.forecast;

import java.util.HashMap;
import java.util.Map;

public class Forecast {

    /** Simple constant-rate compounding.  O(n) time, O(n) stack. */
    public static double futureValue(double present, double growthRate, int years) {
        if (years == 0) return present;
        return futureValue(present, growthRate, years - 1) * (1 + growthRate);
    }

    /** Iterative variant - O(n) time, O(1) space. Best in production. */
    public static double futureValueIterative(double present, double growthRate, int years) {
        double value = present;
        for (int i = 0; i < years; i++) value *= (1 + growthRate);
        return value;
    }

    /** Memoized variant for path-dependent multi-scenario growth rates. */
    public static double futureValueMemo(double present, double[] rates, int year, Map<Integer, Double> cache) {
        if (year == 0) return present;
        Double cached = cache.get(year);
        if (cached != null) return cached;
        double value = futureValueMemo(present, rates, year - 1, cache) * (1 + rates[year - 1]);
        cache.put(year, value);
        return value;
    }

    public static void main(String[] args) {
        System.out.printf("Recursive:   %.2f%n", futureValue(1000, 0.08, 10));
        System.out.printf("Iterative:   %.2f%n", futureValueIterative(1000, 0.08, 10));
        double[] rates = {0.05, 0.06, 0.07, 0.08, 0.09, 0.10, 0.08, 0.07, 0.06, 0.05};
        System.out.printf("Multi-rate:  %.2f%n", futureValueMemo(1000, rates, rates.length, new HashMap<>()));
    }
}
