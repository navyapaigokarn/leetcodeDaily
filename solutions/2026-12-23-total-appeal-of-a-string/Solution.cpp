// 2262. Total Appeal of A String
// https://leetcode.com/problems/total-appeal-of-a-string/

#include <string>
#include <vector>

using namespace std;

class Solution {
public:
    long long appealSum(string s) {
        long long totalAppeal = 0;
        long long currentAppeal = 0;
        vector<int> lastOccurrence(26, -1);
        
        for (int i = 0; i < s.length(); i++) {
            int ch = s[i] - 'a';
            currentAppeal += (i - lastOccurrence[ch]);
            totalAppeal += currentAppeal;
            lastOccurrence[ch] = i;
        }
        
        return totalAppeal;
    }
};
