package leetcode.contests;

import java.util.HashMap;

// lc.4145. Count Subarrays With Exactly Two Equal Endpoints
// Q2 of biweekly contest 198(19/12/26)

public class CountSubarrays {
    class Solution {
        // optimized solution
        public int countSubarrays(int[] nums) {
            int count = 0;
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int element = nums[i];

                if (map.containsKey(element))
                    count++;

                map.put(element, i);
            }
            return count;
        }

        // brute force solution
        // tle

        public static int countSubarrays2(int[] nums) {
            int count = 0;
            for (int i = 0; i < nums.length - 1; i++) {
                int first = nums[i];
                int last = nums[i];
                HashMap<Integer, Integer> map = new HashMap<>();
                map.put(first, 1);

                for (int j = i + 1; j < nums.length; j++) {
                    last = nums[j];
                    map.put(last, map.getOrDefault(last, 0) + 1);

                    if (first == last && map.get(first) == 2)
                        count += 1;
                }
            }
            return count;
        }
    }
}
