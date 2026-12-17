package leetcode.Recursion;

import java.util.ArrayList;
import java.util.List;

// lc 17. Letter Combinations of a Phone Number
// similar to combinations, but here we have a mapping of digits to letters, and we need to generate all possible combinations of letters for a given string of digits. The approach uses recursion and backtracking to explore all possible letter combinations.

public class PhoneCom {
    class Solution {
        public List<String> letterCombinations(String digits) {
            List<String> result = new ArrayList<>();
            String[] mapping = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
            comb(result, mapping, digits, 0, new StringBuilder());

            return result;
        }

        static void comb(List<String> result, String[] mapping, String digits, int index, StringBuilder current) {
            if (index == digits.length()) {
                result.add(current.toString());
                return;
            }

            String letters = mapping[digits.charAt(index) - '0'];

            for (int i = 0; i < letters.length(); i++) {
                current.append(letters.charAt(i));
                comb(result, mapping, digits, index + 1, current);
                current.deleteCharAt(current.length() - 1);
            }
        }
    }
}