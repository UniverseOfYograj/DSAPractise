// LeetCode 62. Unique Paths (Medium)
// Approach: Top-Down DP (Memoization) | Time: O(m * n) | Space: O(m * n)

class Solution {
    int [][]dp=new int[101][101];
    public int uniquePaths(int m, int n) {
        return solve(0, 0, m, n);
    }

    public int solve(int i, int j, int m, int n) {

        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        if (i >= m || j >= n) {
            return 0;
        }
        if(dp[i][j]!=0)return dp[i][j];

        int right = solve(i, j + 1, m, n);

        int down = solve(i + 1, j, m, n);

        return dp[i][j]=right + down;
    }
}
