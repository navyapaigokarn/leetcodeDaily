// 2060. Check if an Original String Exists Given Two Encoded Strings
// https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

#include <string>
#include <vector>
#include <cstring>

using namespace std;

class Solution {
    int memo[41][41][2000];
    string str1, str2;

    bool dfs(int i, int j, int diff) {
        if (i == str1.length() && j == str2.length()) {
            return diff == 1000;
        }
        if (memo[i][j][diff] != -1) {
            return memo[i][j][diff];
        }

        bool res = false;

        if (diff == 1000) {
            if (i < str1.length() && !isdigit(str1[i]) &&
                j < str2.length() && !isdigit(str2[j])) {
                if (str1[i] == str2[j]) {
                    if (dfs(i + 1, j + 1, 1000)) {
                        return memo[i][j][diff] = 1;
                    }
                }
            }
            if (i < str1.length() && isdigit(str1[i])) {
                int num = 0;
                int idx = i;
                while (idx < str1.length() && isdigit(str1[idx])) {
                    num = num * 10 + (str1[idx] - '0');
                    idx++;
                    if (dfs(idx, j, 1000 + num)) {
                        return memo[i][j][diff] = 1;
                    }
                }
            }
            if (j < str2.length() && isdigit(str2[j])) {
                int num = 0;
                int idx = j;
                while (idx < str2.length() && isdigit(str2[idx])) {
                    num = num * 10 + (str2[idx] - '0');
                    idx++;
                    if (dfs(i, idx, 1000 - num)) {
                        return memo[i][j][diff] = 1;
                    }
                }
            }
        } else if (diff > 1000) {
            if (j < str2.length() && !isdigit(str2[j])) {
                res = dfs(i, j + 1, diff - 1);
            } else if (j < str2.length() && isdigit(str2[j])) {
                int num = 0;
                int idx = j;
                while (idx < str2.length() && isdigit(str2[idx])) {
                    num = num * 10 + (str2[idx] - '0');
                    idx++;
                    if (dfs(i, idx, diff - num)) {
                        res = true;
                        break;
                    }
                }
            }
        } else {
            if (i < str1.length() && !isdigit(str1[i])) {
                res = dfs(i + 1, j, diff + 1);
            } else if (i < str1.length() && isdigit(str1[i])) {
                int num = 0;
                int idx = i;
                while (idx < str1.length() && isdigit(str1[idx])) {
                    num = num * 10 + (str1[idx] - '0');
                    idx++;
                    if (dfs(idx, j, diff + num)) {
                        res = true;
                        break;
                    }
                }
            }
        }

        return memo[i][j][diff] = res ? 1 : 0;
    }

public:
    bool possiblyEquals(string s1, string s2) {
        str1 = s1;
        str2 = s2;
        memset(memo, -1, sizeof(memo));
        return dfs(0, 0, 1000);
    }
};
