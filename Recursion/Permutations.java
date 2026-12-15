package leetcode.Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


// permuattion logic is inspired from this

// static void skip(String p, String up) {
//         if (up.isEmpty()) {
//             System.out.println(p);
//             return;
//         }
//         for (int i = 0; i < p.length() + 1; i++) {
//             skip(p.substring(0, i) + up.charAt(0) + p.substring(i, p.length()), up.substring(1));
//         }
//     }

public class Permutations {
    // approach 1: without swapping
    // auxiliary space is O(n^2) and time complexity is O(n*n!)

    static ArrayList<ArrayList<Integer>> permutations(ArrayList<Integer> ans, int[] nums) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        if (nums.length == 0) {
            result.add(new ArrayList<>(ans));
            return result;
        }

        for (int i = 0; i <= ans.size(); i++) {

            List<Integer> first = ans.subList(0, i);
            int element = nums[0];
            List<Integer> last = ans.subList(i, ans.size());

            ArrayList<Integer> newAns = new ArrayList<>();

            newAns.addAll(first);
            newAns.add(element);
            newAns.addAll(last);

            ArrayList<ArrayList<Integer>> recursiveResult = permutations(newAns,
                    Arrays.copyOfRange(nums, 1, nums.length));

            result.addAll(recursiveResult);
        }

        return result;
    }



    // with swapping
    // auxiliary space is O(n) and time complexity is O(n*n!)
    static ArrayList<ArrayList<Integer>> permutations(int[] nums) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        helper(nums, 0, result);

        return result;
    }

    static void helper(int[] nums, int index,
            ArrayList<ArrayList<Integer>> result) {

        if (index == nums.length) {

            ArrayList<Integer> temp = new ArrayList<>();

            for (int num : nums) {
                temp.add(num);
            }

            result.add(temp);
            return;
        }

        for (int i = index; i < nums.length; i++) {

            // Swap
            swap(nums, index, i);

            // Recursive call
            helper(nums, index + 1, result);

            // Backtrack
            swap(nums, index, i);
        }
    }

    static void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
