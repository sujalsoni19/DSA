package leetcode.String;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

// lc. 3545. Minimum Deletions for At Most K Distinct Characters
//potd - 22 december 2026

public class MinDeletion {
    // using hashmap and list
    // more memory overhead
    public static int demo(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (k >= map.size())
            return 0;

        // Sort only the frequency counts ascending
        List<Integer> counts = new ArrayList<>(map.values());
        Collections.sort(counts);

        // Delete all occurrences of the (distinct - k) rarest characters
        int deletions = 0;
        int toRemove = counts.size() - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }

    // using array -> recommended
    public static int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);
        int count = 0;

        for (int i = 25 - k; i >= 0; i--) {
            if (freq[i] == 0)
                break;
            count += freq[i];
        }
        return count;
    }
}
