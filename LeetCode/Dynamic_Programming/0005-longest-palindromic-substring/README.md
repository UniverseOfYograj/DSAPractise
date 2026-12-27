# 5. Longest Palindromic Substring

- **Problem Link:** [LeetCode 5 — Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/)
- **Difficulty:** Medium
- **Topic:** Dynamic Programming, String

## Approaches

| File | Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- | :--- |
| [`BruteForce.java`](./BruteForce.java) | Check all substrings for palindrome | `O(n^3)` | `O(n)` | 144 / 145 passed (TLE) |
| [`Optimal.java`](./Optimal.java) | Expand Around Center | `O(n^2)` | `O(1)` | Accepted |
