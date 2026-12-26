// 3842. Toggle Light Bulbs
// https://leetcode.com/problems/toggle-light-bulbs/

#include <vector>
#include <algorithm>
#include <unordered_set>

class Solution {
public:
    std::vector<int> toggleLightBulbs(std::vector<int>& bulbs) {
        std::unordered_set<int> onBulbs;
        for (int b : bulbs) {
            if (onBulbs.count(b)) {
                onBulbs.erase(b);
            } else {
                onBulbs.insert(b);
            }
        }
        std::vector<int> result(onBulbs.begin(), onBulbs.end());
        std::sort(result.begin(), result.end());
        return result;
    }
};
