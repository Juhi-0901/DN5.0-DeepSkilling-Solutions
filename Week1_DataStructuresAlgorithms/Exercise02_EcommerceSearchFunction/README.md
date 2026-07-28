# Exercise 2: E-commerce Search Function

**Big-O primer:** describes growth as input size increases; ignores constants and lower-order terms.
- Linear search: O(n) worst / average, O(1) best.
- Binary search: O(log n), needs sorted array. O(1) best.

For an e-commerce catalogue, if the product list is prepared server-side (sortable once at ingest) and queried millions of times, binary search wins. For streaming or ad-hoc data, linear search is simpler.
