// 2104. Sum of Subarray Ranges
// https://leetcode.com/problems/sum-of-subarray-ranges/

import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long res = 0;
        Stack<Integer> stack = new Stack<>();
        
        long[] minLeft = new long[n];
        long[] minRight = new long[n];
        long[] maxLeft = new long[n];
        long[] maxRight = new long[n];
        
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            minLeft[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            minRight[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }
        
        stack.clear();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            maxLeft[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            maxRight[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }
        
        for (int i = 0; i < n; i++) {
            long maxCount = maxLeft[i] * maxRight[i];
            long minCount = minLeft[i] * minRight[i];
            res += (maxCount - minCount) * (long) nums[i];
        }
        
        return res;
    }
}
