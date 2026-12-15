package leetcode.Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// lc.40. combination sum II
// same as comsum, so we increase index and sort array for early breaking and also check for duplicates at same recursive level; 

public class ComSum2 {
    class Solution {
        public List<List<Integer>> combinationSum2(int[] candidates, int target) {
            List<List<Integer>> result = new ArrayList<>();
            Arrays.sort(candidates);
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
                if (i > index && nums[i] == nums[i - 1])
                    continue;
                if (nums[i] > remainingTarget)
                    break;
                current.add(nums[i]);
                backtrack(result, nums, remainingTarget - nums[i], i + 1, current);
                current.remove(current.size() - 1);
            }
        }
    }
}
