// 3500. Minimum Cost to Divide Array Into Subarrays
// https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/

#include <vector>
#include <algorithm>
#include <climits>

using namespace std;

class Solution {
public:
    long long minimumCost(vector<int>& nums, vector<int>& cost, int k) {
        int n = nums.size();
        vector<long long> prefNums(n + 1, 0);
        vector<long long> prefCost(n + 1, 0);
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        vector<vector<long long>> dp(n + 1, vector<long long>(n + 1, LLONG_MAX / 4));
        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                for (int l = 0; l < i; l++) {
                    long long sumNums = prefNums[i];
                    long long sumCost = prefCost[i] - prefCost[l];
                    long long subCost = (sumNums + (long long)k * j) * sumCost;
                    dp[i][j] = min(dp[i][j], dp[l][j - 1] + subCost);
                }
            }
        }

        long long ans = LLONG_MAX;
        for (int j = 1; j <= n; j++) {
            ans = min(ans, dp[n][j]);
        }
        return ans;
    }
};
