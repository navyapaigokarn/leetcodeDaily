// 3545. Minimum Deletions for At Most K Distinct Characters
// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        List<Integer> freqs = new ArrayList<>();
        for (int c : count) {
            if (c > 0) {
                freqs.add(c);
            }
        }
        Collections.sort(freqs);
        int distinct = freqs.size();
        int deletions = 0;
        for (int i = 0; i < distinct - k; i++) {
            deletions += freqs.get(i);
        }
        return deletions;
    }
}
