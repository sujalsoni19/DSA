package leetcode.Recursion;

import java.util.ArrayList;
import java.util.List;

// lc.77. combinations

public class Combination {
    class Solution {
        public List<List<Integer>> combine(int n, int k) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, n, k, 1, new ArrayList<>());
            return result;
        }

        static void backtrack(List<List<Integer>> result, int n, int k, int now, ArrayList<Integer> current) {
            if (current.size() == k) {
                result.add(new ArrayList<>(current));
                return;
            }

            for (int i = now; i <= n; i++) {
                current.add(i);
                backtrack(result, n, k, i + 1, current);
                current.remove(current.size() - 1);
            }
        }
    }
}
