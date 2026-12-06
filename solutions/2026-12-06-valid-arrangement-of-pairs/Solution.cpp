// 2097. Valid Arrangement of Pairs
// https://leetcode.com/problems/valid-arrangement-of-pairs/

#include <vector>
#include <unordered_map>
#include <stack>
#include <deque>
#include <algorithm>

using namespace std;

class Solution {
public:
    vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {
        unordered_map<int, deque<int>> graph;
        unordered_map<int, int> inDegree;
        unordered_map<int, int> outDegree;

        for (const auto& p : pairs) {
            int u = p[0], v = p[1];
            graph[u].push_back(v);
            outDegree[u]++;
            inDegree[v]++;
        }

        int startNode = pairs[0][0];
        for (auto& [node, out] : outDegree) {
            if (out > inDegree[node]) {
                startNode = node;
                break;
            }
        }

        vector<int> path;
        stack<int> st;
        st.push(startNode);

        while (!st.empty()) {
            int curr = st.top();
            auto& neighbors = graph[curr];
            if (!neighbors.empty()) {
                int next = neighbors.front();
                neighbors.pop_front();
                st.push(next);
            } else {
                path.push_back(curr);
                st.pop();
            }
        }

        reverse(path.begin(), path.end());
        vector<vector<int>> result(pairs.size(), vector<int>(2));
        for (size_t i = 0; i < pairs.size(); ++i) {
            result[i] = {path[i], path[i + 1]};
        }

        return result;
    }
};
