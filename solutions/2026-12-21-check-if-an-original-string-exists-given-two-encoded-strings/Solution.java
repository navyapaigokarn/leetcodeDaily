// 2060. Check if an Original String Exists Given Two Encoded Strings
// https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

import java.util.*;

class Solution {
    private Boolean[][][] memo;
    private String str1, str2;

    public boolean possiblyEquals(String s1, String s2) {
        str1 = s1;
        str2 = s2;
        memo = new Boolean[41][41][2000];
        return dfs(0, 0, 1000);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == str1.length() && j == str2.length()) {
            return diff == 1000;
        }
        if (memo[i][j][diff] != null) {
            return memo[i][j][diff];
        }

        boolean res = false;

        if (diff == 1000) {
            if (i < str1.length() && !Character.isDigit(str1.charAt(i)) &&
                j < str2.length() && !Character.isDigit(str2.charAt(j))) {
                if (str1.charAt(i) == str2.charAt(j)) {
                    if (dfs(i + 1, j + 1, 1000)) {
                        return memo[i][j][diff] = true;
                    }
                }
            }
            if (i < str1.length() && Character.isDigit(str1.charAt(i))) {
                int num = 0;
                int idx = i;
                while (idx < str1.length() && Character.isDigit(str1.charAt(idx))) {
                    num = num * 10 + (str1.charAt(idx) - '0');
                    idx++;
                    if (dfs(idx, j, 1000 + num)) {
                        return memo[i][j][diff] = true;
                    }
                }
            }
            if (j < str2.length() && Character.isDigit(str2.charAt(j))) {
                int num = 0;
                int idx = j;
                while (idx < str2.length() && Character.isDigit(str2.charAt(idx))) {
                    num = num * 10 + (str2.charAt(idx) - '0');
                    idx++;
                    if (dfs(i, idx, 1000 - num)) {
                        return memo[i][j][diff] = true;
                    }
                }
            }
        } else if (diff > 1000) {
            if (j < str2.length() && !Character.isDigit(str2.charAt(j))) {
                res = dfs(i, j + 1, diff - 1);
            } else if (j < str2.length() && Character.isDigit(str2.charAt(j))) {
                int num = 0;
                int idx = j;
                while (idx < str2.length() && Character.isDigit(str2.charAt(idx))) {
                    num = num * 10 + (str2.charAt(idx) - '0');
                    idx++;
                    if (dfs(i, idx, diff - num)) {
                        res = true;
                        break;
                    }
                }
            }
        } else {
            if (i < str1.length() && !Character.isDigit(str1.charAt(i))) {
                res = dfs(i + 1, j, diff + 1);
            } else if (i < str1.length() && Character.isDigit(str1.charAt(i))) {
                int num = 0;
                int idx = i;
                while (idx < str1.length() && Character.isDigit(str1.charAt(idx))) {
                    num = num * 10 + (str1.charAt(idx) - '0');
                    idx++;
                    if (dfs(idx, j, diff + num)) {
                        res = true;
                        break;
                    }
                }
            }
        }

        return memo[i][j][diff] = res;
    }
}
