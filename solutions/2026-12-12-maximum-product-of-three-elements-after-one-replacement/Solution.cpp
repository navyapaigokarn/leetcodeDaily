// 3732. Maximum Product of Three Elements After One Replacement
// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

#include <vector>
#include <algorithm>
#include <climits>

using namespace std;

class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int n = nums.size();
        long long maxProd = LLONG_MIN;

        vector<long long> maxVals(n), maxValsRight(n);
        vector<long long> minVals(n), minValsRight(n);

        long long curMax = LLONG_MIN;
        for (int i = 0; i < n; i++) {
            maxVals[i] = curMax;
            curMax = max(curMax, (long long)nums[i]);
        }

        curMax = LLONG_MIN;
        for (int i = n - 1; i >= 0; i--) {
            maxValsRight[i] = curMax;
            curMax = max(curMax, (long long)nums[i]);
        }

        long long curMin = LLONG_MAX;
        for (int i = 0; i < n; i++) {
            minVals[i] = curMin;
            curMin = min(curMin, (long long)nums[i]);
        }

        curMin = LLONG_MAX;
        for (int i = n - 1; i >= 0; i--) {
            minValsRight[i] = curMin;
            curMin = min(curMin, (long long)nums[i]);
        }

        for (int i = 0; i < n; i++) {
            long long bestOtherMax = max(maxVals[i], maxValsRight[i]);
            if (bestOtherMax != LLONG_MIN) {
                maxProd = max(maxProd, 100000LL * bestOtherMax * abs((long long)nums[i]));
            }
            long long bestOtherMin = min(minVals[i], minValsRight[i]);
            if (bestOtherMin != LLONG_MAX && bestOtherMin < 0) {
                maxProd = max(maxProd, 100000LL * abs(bestOtherMin) * abs((long long)nums[i]));
            }
        }

        vector<long long> allMax(3, LLONG_MIN);
        vector<long long> allMin(3, LLONG_MAX);

        for (int x : nums) {
            if (x > allMax[0]) {
                allMax[2] = allMax[1];
                allMax[1] = allMax[0];
                allMax[0] = x;
            } else if (x > allMax[1]) {
                allMax[2] = allMax[1];
                allMax[1] = x;
            } else if (x > allMax[2]) {
                allMax[2] = x;
            }

            if (x < allMin[0]) {
                allMin[2] = allMin[1];
                allMin[1] = allMin[0];
                allMin[0] = x;
            } else if (x < allMin[1]) {
                allMin[2] = allMin[1];
                allMin[1] = x;
            } else if (x < allMin[2]) {
                allMin[2] = x;
            }
        }

        if (allMax[0] != LLONG_MIN && allMax[1] != LLONG_MIN && allMax[2] != LLONG_MIN) {
            maxProd = max(maxProd, allMax[0] * allMax[1] * allMax[2]);
        }
        if (allMin[0] != LLONG_MAX && allMin[1] != LLONG_MAX && allMin[2] != LLONG_MAX) {
            maxProd = max(maxProd, allMin[0] * allMin[1] * allMin[2]);
        }
        if (allMin[0] != LLONG_MAX && allMin[1] != LLONG_MAX && allMax[0] != LLONG_MIN) {
            maxProd = max(maxProd, allMin[0] * allMin[1] * allMax[0]);
        }

        return maxProd;
    }
};
