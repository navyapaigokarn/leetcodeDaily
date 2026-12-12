// 3732. Maximum Product of Three Elements After One Replacement
// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long maxProd = Long.MIN_VALUE;
        
        long[] maxVals = new long[n];
        long curMax = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            maxVals[i] = curMax;
            curMax = Math.max(curMax, nums[i]);
        }
        
        long[] maxValsRight = new long[n];
        curMax = Long.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            maxValsRight[i] = curMax;
            curMax = Math.max(curMax, nums[i]);
        }
        
        long[] minVals = new long[n];
        long curMin = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            minVals[i] = curMin;
            curMin = Math.min(curMin, nums[i]);
        }
        
        long[] minValsRight = new long[n];
        curMin = Long.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            minValsRight[i] = curMin;
            curMin = Math.min(curMin, nums[i]);
        }

        for (int i = 0; i < n; i++) {
            long leftMax = maxVals[i];
            long rightMax = maxValsRight[i];
            long bestOtherMax = Math.max(leftMax, rightMax);
            if (bestOtherMax != Long.MIN_VALUE) {
                maxProd = Math.max(maxProd, 100000L * bestOtherMax * Math.abs(nums[i]));
            }
            
            long leftMin = minVals[i];
            long rightMin = minValsRight[i];
            long bestOtherMin = Math.min(leftMin, rightMin);
            if (bestOtherMin != Long.MAX_VALUE && bestOtherMin < 0) {
                maxProd = Math.max(maxProd, 100000L * Math.abs(bestOtherMin) * Math.abs(nums[i]));
            }
        }

        long[] allMax = new long[3];
        long[] allMin = new long[3];
        java.util.Arrays.fill(allMax, Long.MIN_VALUE);
        java.util.Arrays.fill(allMin, Long.MAX_VALUE);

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

        if (allMax[0] != Long.MIN_VALUE && allMax[1] != Long.MIN_VALUE && allMax[2] != Long.MIN_VALUE) {
            maxProd = Math.max(maxProd, (long)allMax[0] * allMax[1] * allMax[2]);
        }
        if (allMin[0] != Long.MAX_VALUE && allMin[1] != Long.MAX_VALUE && allMax[2] != Long.MAX_VALUE) {
            maxProd = Math.max(maxProd, (long)allMin[0] * allMin[1] * allMin[2]);
        }
        if (allMin[0] != Long.MAX_VALUE && allMin[1] != Long.MAX_VALUE && allMax[0] != Long.MIN_VALUE) {
            maxProd = Math.max(maxProd, (long)allMin[0] * allMin[1] * allMax[0]);
        }

        return maxProd;
    }
}
