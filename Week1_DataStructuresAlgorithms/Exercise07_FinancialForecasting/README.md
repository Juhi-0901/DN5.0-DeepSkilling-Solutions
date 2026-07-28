# Exercise 7: Financial Forecasting

Naive recursion: `future = present * (1 + rate)^years` computed recursively - O(n) time / O(n) stack.
Adding memoization is unnecessary here because the recursion has no overlapping sub-problems.
For multi-scenario forecasting (variable growth rates per period) memoization becomes valuable - shown below.
