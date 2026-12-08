// 2256. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference/

#include <vector>
#include <cmath>
#include <numeric>
#include <algorithm>

class Solution {
public:
    int minimumAverageDifference(std::vector<int>& nums) {
        int n = nums.size();
        long long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long long leftSum = 0;
        long long minAvgDiff = -1;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long long rightSum = totalSum - leftSum;

            long long leftAvg = leftSum / (i + 1);
            long long rightAvg = (n - i - 1 == 0) ? 0 : rightSum / (n - i - 1);

            long long diff = std::abs(leftAvg - rightAvg);

            if (minAvgDiff == -1 || diff < minAvgDiff) {
                minAvgDiff = diff;
                minIndex = i;
            }
        }

        return minIndex;
    }
};
