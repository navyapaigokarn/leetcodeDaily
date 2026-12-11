// 3983. Subsequence After One Replacement
// https://leetcode.com/problems/subsequence-after-one-replacement/

#include <string>
using namespace std;

class Solution {
public:
    bool canMakeSubsequence(string s, string t) {
        int i = 0, j = 0;
        int n = s.length(), m = t.length();
        while (i < n && j < m) {
            char c1 = s[i];
            char c2 = t[j];
            if (c1 == c2) {
                i++;
                j++;
            } else {
                j++;
            }
        }
        return i == n;
    }
};
