// 2088. Count Fertile Pyramids in a Land
// https://leetcode.com/problems/count-fertile-pyramids-in-a-land/

class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }
        
        int ans = 0;
        
        // Count regular pyramids
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    int h = Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]);
                    h = Math.min(h, dp[i + 1][j]);
                    dp[i][j] = h + 1;
                    ans += h;
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        
        // Reset dp for inverse pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }
        
        // Count inverse pyramids
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    int h = Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1]);
                    h = Math.min(h, dp[i - 1][j]);
                    dp[i][j] = h + 1;
                    ans += h;
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        
        return ans;
    }
}
