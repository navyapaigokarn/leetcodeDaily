// 3545. Minimum Deletions for At Most K Distinct Characters
// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

#include <string>
#include <vector>
#include <algorithm>

class Solution {
public:
    int minDeletion(std::string s, int k) {
        std::vector<int> count(26, 0);
        for (char c : s) {
            count[c - 'a']++;
        }
        std::vector<int> freqs;
        for (int c : count) {
            if (c > 0) {
                freqs.push_back(c);
            }
        }
        std::sort(freqs.begin(), freqs.end());
        int distinct = freqs.size();
        int deletions = 0;
        for (int i = 0; i < distinct - k; ++i) {
            deletions += freqs[i];
        }
        return deletions;
    }
};
