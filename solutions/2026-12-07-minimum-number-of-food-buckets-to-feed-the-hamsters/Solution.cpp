// 2086. Minimum Number of Food Buckets to Feed the Hamsters
// https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/

#include <string>
#include <vector>

class Solution {
public:
    int minimumBuckets(std::string hamsters) {
        int n = hamsters.length();
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters[i] == 'H') {
                if (i + 1 < n && hamsters[i + 1] == '.') {
                    ans++;
                    hamsters[i + 1] = 'X';
                    i += 2;
                } else if (i - 1 >= 0 && hamsters[i - 1] == '.') {
                    ans++;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
};
