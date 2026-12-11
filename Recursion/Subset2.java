package leetcode.Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// lc. 90. Subsets II

public class Subset2 {
    class Solution {
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            Arrays.sort(nums);
            List<List<Integer>> outer = new ArrayList<>();

            outer.add(new ArrayList<>());

            int start = 0;
            int end = 0;

            for (int j = 0; j < nums.length; j++) {
                int n = outer.size();
                start = 0;

                if (j > 0 && nums[j] == nums[j - 1])
                    start = end + 1;

                end = outer.size() - 1;

                for (int i = start; i <= end; i++) {
                    List<Integer> inner = new ArrayList<>(outer.get(i));
                    inner.add(nums[j]);
                    outer.add(inner);
                }
            }

            return outer;
        }
    }
}
