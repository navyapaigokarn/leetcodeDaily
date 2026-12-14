// 2088. Count Fertile Pyramids in a Land
// https://leetcode.com/problems/count-fertile-pyramids-in-a-land/

#include <vector>
#include <algorithm>

using namespace std;

class Solution {
public:
    int countPyramids(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        
        vector<vector<int>> dp = grid;
        int ans = 0;
        
        // Regular pyramids
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    int h = min({dp[i + 1][j - 1], dp[i + 1][j + 1], dp[i + 1][j]});
                    dp[i][j] = h + 1;
                    ans += h;
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        
        dp = grid;
        // Inverse pyramids
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    int h = min({dp[i - 1][j - 1], dp[i - 1][j + 1], dp[i - 1][j]});
                    dp[i][j] = h + 1;
                    ans += h;
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        
        return ans;
    }
};
