package leetcode.String;

import java.util.Arrays;
import java.util.HashMap;

// lc. 828. Count Unique Characters of All Substrings of a Given String
// potd - 23 december 2026
// approach - contribution of each character in the string. start of a substring can be from prev+1 to i and end of a substring can be from i to n-1. so contribution of each character is (i - prev[i]) * (n - i). lastIndex is the last index of the character in the string. if it is not present then lastIndex = -1.

public class UniqueCharacters {
    class Solution {

        // optimized approach
        // o(n) time and o(n) space
        public static int uniqueLetterString(String s) {
            int n = s.length();

            int[] prev = new int[n];
            int[] next = new int[n];

            int[] last = new int[26];
            Arrays.fill(last, -1);

            for (int i = 0; i < n; i++) {
                int ch = s.charAt(i) - 'A';
                prev[i] = last[ch];
                last[ch] = i;
            }

            Arrays.fill(last, n);

            for (int i = n - 1; i >= 0; i--) {
                int ch = s.charAt(i) - 'A';
                next[i] = last[ch];
                last[ch] = i;
            }

            int res = 0;

            for (int i = 0; i < n; i++) {
                res += (i - prev[i]) * (next[i] - i);
            }
            return res;
        }

    }

    // brute force approach
    public static int uniqueLetterString(String s) {
        int res = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                res += count(sub);
            }
        }

        return res;
    }

    static int count(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int count = 0;

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (int value : map.values()) {
            if (value == 1)
                count++;
        }
        return count;
    }
}
