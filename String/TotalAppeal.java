package leetcode.String;

import java.util.Arrays;

// lc. 2262. Total Appeal of A String
// potd - 23 december 2026
// approach - contribution of each character in the string. start of a substring can be from 0 to i and end of a substring can be from i to n-1. so contribution of each character is (i - lastIndex) * (n - i). lastIndex is the last index of the character in the string. if it is not present then lastIndex = -1.

public class TotalAppeal {
    class Solution {
        public long appealSum(String s) {
            int n = s.length();
            long contribution = 0;
            long ans = 0;

            int[] map = new int[26];
            Arrays.fill(map, -1);

            for (int i = 0; i < n; i++) {
                char ch = s.charAt(i);

                contribution = (long) (i - map[ch - 'a']) * (n - i);
                ans += contribution;

                map[ch - 'a'] = i;
            }
            return ans;
        }
    }
}
