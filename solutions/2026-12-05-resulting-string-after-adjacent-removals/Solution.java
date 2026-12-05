// 3561. Resulting String After Adjacent Removals
// https://leetcode.com/problems/resulting-string-after-adjacent-removals/

class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            while (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);
                int diff = Math.abs(top - c);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    c = 0; // consumed
                    break;
                } else {
                    break;
                }
            }
            if (c != 0) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
