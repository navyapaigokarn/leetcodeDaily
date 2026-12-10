// 2295. Replace Elements in an Array
// https://leetcode.com/problems/replace-elements-in-an-array/

#include <vector>
#include <unordered_map>

class Solution {
public:
    std::vector<int> arrayChange(std::vector<int>& nums, std::vector<std::vector<int>>& operations) {
        std::unordered_map<int, int> pos;
        for (int i = 0; i < nums.size(); ++i) {
            pos[nums[i]] = i;
        }
        for (const auto& op : operations) {
            int u = op[0];
            int v = op[1];
            int idx = pos[u];
            pos.erase(u);
            nums[idx] = v;
            pos[v] = idx;
        }
        return nums;
    }
};
