// 1961. Check If String Is a Prefix of Array
// https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            String current = sb.toString();
            if (current.equals(s)) {
                return true;
            }
            if (current.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}
