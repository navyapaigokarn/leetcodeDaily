// 2295. Replace Elements in an Array
// https://leetcode.com/problems/replace-elements-in-an-array/

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int u = op[0];
            int v = op[1];
            int idx = map.get(u);
            map.remove(u);
            nums[idx] = v;
            map.put(v, idx);
        }
        return nums;
    }
}
