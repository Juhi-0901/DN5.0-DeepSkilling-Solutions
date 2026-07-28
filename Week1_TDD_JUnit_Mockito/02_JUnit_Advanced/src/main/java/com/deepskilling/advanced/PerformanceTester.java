package com.deepskilling.advanced;

public class PerformanceTester {
    public int performTask(int n) throws InterruptedException {
        // Fast task
        Thread.sleep(50);
        int sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        return sum;
    }
    public int slowTask(int n) throws InterruptedException {
        Thread.sleep(2500);
        return n;
    }
}
