// 1202. Smallest String With Swaps
// https://leetcode.com/problems/smallest-string-with-swaps/

import java.util.*;

class Solution {
    private int[] parent;

    private int find(int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i]);
    }

    private void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] res = new char[n];
        for (List<Integer> indices : map.values()) {
            List<Character> chars = new ArrayList<>();
            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(indices);
            Collections.sort(chars);
            for (int i = 0; i < indices.size(); i++) {
                res[indices.get(i)] = chars.get(i);
            }
        }

        return new String(res);
    }
}
