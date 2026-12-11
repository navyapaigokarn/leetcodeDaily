// 3983. Subsequence After One Replacement
// https://leetcode.com/problems/subsequence-after-one-replacement/

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0, j = 0;
        int n = s.length(), m = t.length();
        while (i < n && j < m) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(j);
            if (c1 == c2) {
                i++;
                j++;
            } else {
                j++;
            }
        }
        return i == n;
    }
}
