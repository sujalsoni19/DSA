package leetcode.Recursion;

import java.util.ArrayList;
import java.util.List;

// lc. 131. Palindrome Partitioning
// the approach is to use backtracking to generate all possible partitions of the string and check if each partition is a palindrome. If it is, we add it to the result list. We continue this process until we have explored all possible partitions of the string.

public class PalindromePart {
    class Solution {
        public List<List<String>> partition(String s) {
            List<List<String>> result = new ArrayList<>();
            comb(result, s, 0, new ArrayList<>());
            return result;
        }

        private void comb(List<List<String>> result, String s, int index, List<String> current) {
            if (index == s.length()) {
                result.add(new ArrayList<>(current));
                return;
            }

            for (int i = index; i < s.length(); i++) {
                String sub = s.substring(index, i + 1);

                if (isPalindrome(sub)) {
                    current.add(sub);
                    comb(result, s, i + 1, current);
                    current.remove(current.size() - 1);
                }
            }
        }

        private boolean isPalindrome(String s) {
            int left = 0;
            int right = s.length() - 1;

            while (left < right) {
                if (s.charAt(left) != s.charAt(right))
                    return false;

                left++;
                right--;
            }
            return true;
        }
    }
}
