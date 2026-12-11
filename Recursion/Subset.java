package leetcode.Recursion;

import java.util.ArrayList;
import java.util.List;


// lc. 78. Subsets

// it can also be solved using recursion
// static void skip(String p, String up){
//     if(up.isEmpty()){
//         System.out.println(p);
//         return;
//     }
//     skip(p+up.charAt(0), up.substring(1));
//     skip(p, up.substring(1));
// }
// skip("","abc");    


// iterative approach
public class Subset {
    class Solution {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> outer = new ArrayList<>();

            outer.add(new ArrayList<>());

            for (int j = 0; j < nums.length; j++) {
                int n = outer.size();

                for (int i = 0; i < n; i++) {
                    List<Integer> inner = new ArrayList<>(outer.get(i));
                    inner.add(nums[j]);
                    outer.add(inner);
                }
            }

            return outer;
        }
    }
}