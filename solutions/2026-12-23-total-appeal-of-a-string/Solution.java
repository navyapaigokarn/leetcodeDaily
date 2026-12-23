// 2262. Total Appeal of A String
// https://leetcode.com/problems/total-appeal-of-a-string/

class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
        long currentAppeal = 0;
        int[] lastOccurrence = new int[26];
        java.util.Arrays.fill(lastOccurrence, -1);
        
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            currentAppeal += (i - lastOccurrence[ch]);
            totalAppeal += currentAppeal;
            lastOccurrence[ch] = i;
        }
        
        return totalAppeal;
    }
}
