// 3842. Toggle Light Bulbs
// https://leetcode.com/problems/toggle-light-bulbs/

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> onBulbs = new HashSet<>();
        for (int b : bulbs) {
            if (onBulbs.contains(b)) {
                onBulbs.remove(b);
            } else {
                onBulbs.add(b);
            }
        }
        List<Integer> result = new ArrayList<>(onBulbs);
        Collections.sort(result);
        return result;
    }
}
