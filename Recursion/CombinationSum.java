package leetcode.Recursion;

import java.util.ArrayList;
import java.util.List;

// lc.39. combination sum
// same as combiantions; just same number can be used multiple times; so we don't increase the index in recursive call and also use remainingTarget instead of sumOf(current) to check if we have reached the target or not; this is more efficient than sumOf(current) as we don't have to calculate the sum of current list every time    

public class CombinationSum {
    class Solution {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, candidates, target, 0, new ArrayList<>());
            return result;
        }

        static void backtrack(List<List<Integer>> result, int[] nums, int remainingTarget, int index,
                ArrayList<Integer> current) {
            if (remainingTarget == 0) {
                result.add(new ArrayList<>(current));
                return;
            }

            if (remainingTarget < 0)
                return;

            for (int i = index; i < nums.length; i++) {
                current.add(nums[i]);
                backtrack(result, nums, remainingTarget - nums[i], i, current);
                current.remove(current.size() - 1);
            }
        }
    }
}
