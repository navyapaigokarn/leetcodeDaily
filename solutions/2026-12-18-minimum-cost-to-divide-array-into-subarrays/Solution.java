// 3500. Minimum Cost to Divide Array Into Subarrays
// https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
            for (int j = 0; j < i; j++) {
                long sumNums = prefNums[i];
                long sumCost = prefCost[i] - prefCost[j];
                // Wait, the cost formula is (sum of nums[0..r] + k * i) * (sum of cost[l..r]).
                // Let's re-read carefully:
                // nums[0] + ... + nums[r] + k * i
                // Here i is the 1-based index of the subarray. But wait, in the example 1:
                // Subarray 1: [3, 1], cost is (3 + 1 + 1 * 1) * (4 + 6) = 50
                // Wait, sum of nums[0..r] = 3 + 1 = 4. i = 1. k = 1. So (4 + 1 * 1) * 10 = 50.
                // Subarray 2: [4], r = 2. sum of nums[0..2] = 3 + 1 + 4 = 8. i = 2. k = 1. So (8 + 1 * 2) * 6 = 60.
                // Total = 110.
                // So for subarray ending at r (0-indexed, so length-wise i-th subarray, where i is the number of subarrays so far? No, i is the order: 1 for first, 2 for second).
                // Actually, if we are at step with i subarrays total, the last one has order i.
                // Wait, let's look at DP state.
                // Let dp[j] be min cost to partition prefix of length j.
                // But the formula depends on the *index* of the subarray (1, 2, ...).
                // If we use divide and conquer optimization or convex hull trick, or since n <= 1000, O(n^2) dp.
            }
        }

        // Let's rewrite with O(n^2) DP where dp[i][j] = min cost to partition first i elements into j subarrays.
        long[][] dp2 = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                dp2[i][j] = Long.MAX_VALUE / 4;
            }
        }
        dp2[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                for (int l = 0; l < i; l++) {
                    long sumNums = prefNums[i];
                    long sumCost = prefCost[i] - prefCost[l];
                    long subCost = (sumNums + (long)k * j) * sumCost;
                    dp2[i][j] = Math.min(dp2[i][j], dp2[l][j - 1] + subCost);
                }
            }
        }

        long ans = Long.MAX_VALUE;
        for (int j = 1; j <= n; j++) {
            ans = Math.min(ans, dp2[n][j]);
        }
        return ans;
    }
}
