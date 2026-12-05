// 3561. Resulting String After Adjacent Removals
// https://leetcode.com/problems/resulting-string-after-adjacent-removals/

#include <string>
#include <cmath>
#include <algorithm>

class Solution {
public:
    std::string resultingString(std::string s) {
        std::string sb = "";
        for (char c : s) {
            while (!sb.empty()) {
                char top = sb.back();
                int diff = std::abs(top - c);
                if (diff == 1 || diff == 25) {
                    sb.pop_back();
                    c = '\0';
                    break;
                } else {
                    break;
                }
            }
            if (c != '\0') {
                sb.push_back(c);
            }
        }
        return sb;
    }
};
