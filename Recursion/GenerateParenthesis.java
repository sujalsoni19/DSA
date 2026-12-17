package leetcode.Recursion;

import java.util.ArrayList;
import java.util.List;

// lc. 22. Generate Parentheses
// the approach is to use backtracking to generate all possible combinations of parentheses. We keep track of the number of open and close parentheses used so far, and we only add an open parenthesis if we haven't used up all n open parentheses, and we only add a close parenthesis if we have more open parentheses than close parentheses used so far. We continue this process until we have used up all n open and close parentheses.

public class GenerateParenthesis {
    class Solution {
        public List<String> generateParenthesis(int n) {
            List<String> result = new ArrayList<>();
            comb(result, 0, 0, n, new StringBuilder());
            return result;
        }

        private void comb(List<String> result, int open, int close, int n, StringBuilder current) {
            if (open == n && close == n) {
                result.add(current.toString());
                return;
            }

            if (open < n) {
                current = current.append("(");
                comb(result, open + 1, close, n, current);
                current.deleteCharAt(current.length() - 1);
            }

            if (close < open) {
                current = current.append(")");
                comb(result, open, close + 1, n, current);
                current.deleteCharAt(current.length() - 1);
            }

        }
    }
}
