// 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
// https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] left = new int[n];
        int[] right = new int[n];
        
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }
        
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }
        
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1]);
            }
        }
        
        for (int i = 1; i < n - 1; i++) {
            int len = 1;
            if (nums[i - 1] <= nums[i + 1]) {
                len = left[i - 1] + right[i + 1];
            } else {
                len = Math.max(left[i - 1], right[i + 1]) + 1;
            }
            ans = Math.max(ans, len);
        }
        
        return ans;
    }
}
