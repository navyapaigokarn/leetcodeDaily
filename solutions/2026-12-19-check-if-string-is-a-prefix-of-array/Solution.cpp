// 1961. Check If String Is a Prefix of Array
// https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

#include <string>
#include <vector>

class Solution {
public:
    bool isPrefixString(std::string s, std::vector<std::string>& words) {
        std::string current = "";
        for (const std::string& word : words) {
            current += word;
            if (current == s) {
                return true;
            }
            if (current.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
};
