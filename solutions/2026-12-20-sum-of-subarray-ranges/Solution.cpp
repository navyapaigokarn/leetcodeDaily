// 2104. Sum of Subarray Ranges
// https://leetcode.com/problems/sum-of-subarray-ranges/

#include <vector>
#include <stack>

class Solution {
public:
    long long subArrayRanges(std::vector<int>& nums) {
        int n = nums.size();
        long long res = 0;
        std::stack<int> s;
        
        std::vector<long long> minLeft(n), minRight(n);
        std::vector<long long> maxLeft(n), maxRight(n);
        
        for (int i = 0; i < n; ++i) {
            while (!s.empty() && nums[s.top()] > nums[i]) {
                s.pop();
            }
            minLeft[i] = s.empty() ? i + 1 : i - s.top();
            s.push(i);
        }
        
        while (!s.empty()) s.pop();
        
        for (int i = n - 1; i >= 0; --i) {
            while (!s.empty() && nums[s.top()] >= nums[i]) {
                s.pop();
            }
            minRight[i] = s.empty() ? n - i : s.top() - i;
            s.push(i);
        }
        
        while (!s.empty()) s.pop();
        
        for (int i = 0; i < n; ++i) {
            while (!s.empty() && nums[s.top()] < nums[i]) {
                s.pop();
            }
            maxLeft[i] = s.empty() ? i + 1 : i - s.top();
            s.push(i);
        }
        
        while (!s.empty()) s.pop();
        
        for (int i = n - 1; i >= 0; --i) {
            while (!s.empty() && nums[s.top()] <= nums[i]) {
                s.pop();
            }
            maxRight[i] = s.empty() ? n - i : s.top() - i;
            s.push(i);
        }
        
        for (int i = 0; i < n; ++i) {
            long long maxCount = maxLeft[i] * maxRight[i];
            long long minCount = minLeft[i] * minRight[i];
            res += (maxCount - minCount) * nums[i];
        }
        
        return res;
    }
};
