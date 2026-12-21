package leetcode.String;

// lc 844. Backspace String Compare

public class StringCompare {
    class Solution {
        public static boolean backspaceCompare(String s, String t) {

            StringBuilder a = new StringBuilder();
            StringBuilder b = new StringBuilder();

            for (int i = 0; i < s.length(); i++) {
                if (a.length() > 0 && s.charAt(i) == '#')
                    a.deleteCharAt(a.length() - 1);
                else if (s.charAt(i) != '#')
                    a.append(s.charAt(i));
            }

            for (int i = 0; i < t.length(); i++) {
                if (b.length() > 0 && t.charAt(i) == '#')
                    b.deleteCharAt(b.length() - 1);
                else if (t.charAt(i) != '#')
                    b.append(t.charAt(i));
            }

            return a.toString().equals(b.toString());
        }
    }
}
