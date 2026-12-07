// 2086. Minimum Number of Food Buckets to Feed the Hamsters
// https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/

class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (s[i] == 'H') {
                if (i + 1 < n && s[i + 1] == '.') {
                    ans++;
                    s[i + 1] = 'X';
                    i += 2;
                } else if (i - 1 >= 0 && s[i - 1] == '.') {
                    ans++;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
