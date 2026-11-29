// 2076. Process Restricted Friend Requests
// https://leetcode.com/problems/process-restricted-friend-requests/

class Solution {
    static class DSU {
        int[] parent;
        DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        int find(int i) {
            if (parent[i] == i)
                return i;
            return parent[i] = find(parent[i]);
        }
        boolean union(int i, int j) {
            int root_i = find(i);
            int root_j = find(j);
            if (root_i != root_j) {
                parent[root_i] = root_j;
                return true;
            }
            return false;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int rootU = dsu.find(u);
            int rootV = dsu.find(v);
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }
            boolean ok = true;
            for (int[] r : restrictions) {
                int rx = dsu.find(r[0]);
                int ry = dsu.find(r[1]);
                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                dsu.union(u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
}
