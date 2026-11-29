// 2076. Process Restricted Friend Requests
// https://leetcode.com/problems/process-restricted-friend-requests/

#include <vector>

using namespace std;

class Solution {
    struct DSU {
        vector<int> parent;
        DSU(int n) {
            parent.resize(n);
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int i) {
            if (parent[i] == i)
                return i;
            return parent[i] = find(parent[i]);
        }
        bool unite(int i, int j) {
            int root_i = find(i);
            int root_j = find(j);
            if (root_i != root_j) {
                parent[root_i] = root_j;
                return true;
            }
            return false;
        }
    };

public:
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {
        DSU dsu(n);
        vector<bool> ans(requests.size(), false);
        for (size_t i = 0; i < requests.size(); ++i) {
            int u = requests[i][0];
            int v = requests[i][1];
            int rootU = dsu.find(u);
            int rootV = dsu.find(v);
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }
            bool ok = true;
            for (const auto& r : restrictions) {
                int rx = dsu.find(r[0]);
                int ry = dsu.find(r[1]);
                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                dsu.unite(u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
};
