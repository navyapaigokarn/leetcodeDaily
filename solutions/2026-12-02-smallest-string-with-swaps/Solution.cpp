// 1202. Smallest String With Swaps
// https://leetcode.com/problems/smallest-string-with-swaps/

#include <string>
#include <vector>
#include <numeric>
#include <algorithm>
#include <map>

using namespace std;

class Solution {
    vector<int> parent;

    int find(int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i]);
    }

    void unite(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
        }
    }

public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        int n = s.length();
        parent.resize(n);
        iota(parent.begin(), parent.end(), 0);

        for (const auto& pair : pairs) {
            unite(pair[0], pair[1]);
        }

        map<int, vector<int>> indicesMap;
        for (int i = 0; i < n; ++i) {
            indicesMap[find(i)].push_back(i);
        }

        for (auto& pair : indicesMap) {
            auto& indices = pair.second;
            string chars = "";
            for (int idx : indices) {
                chars += s[idx];
            }
            sort(indices.begin(), indices.end());
            sort(chars.begin(), chars.end());
            for (size_t i = 0; i < indices.size(); ++i) {
                s[indices[i]] = chars[i];
            }
        }

        return s;
    }
};
