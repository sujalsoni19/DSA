package leetcode.Array;

// lc 713. Subarray Product Less Than K

public class SubArrProdLessThank {
    class Solution {
        // brute force approach
        public int numSubarrayProductLessThanK(int[] nums, int k) {
            int count = 0;
            for (int i = 0; i < nums.length - 1; i++) {
                int product = nums[i];

                for (int j = i + 1; j < nums.length; j++) {
                    product *= nums[j];
                    if (product < k)
                        count++;
                    else
                        break;
                }
            }

            for (int n : nums) {
                if (n < k)
                    count++;
            }

            return count;
        }
    }

    // optimal approach
    // sliding window approach: approach is to maintain a window of elements whose product is less than k. If the product exceeds k, we shrink the window from the left until the product is less than k again. The number of subarrays ending at the current right index can be calculated as (right - left + 1).

    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count = 0;
        int left = 0;
        int prod = 1;

        if(k<=1) return 0;

        for(int right=0; right<nums.length; right++){
            prod *= nums[right];

            while(prod>=k){
                prod /= nums[left];
                left++;
            }

            count += right-left+1; 
        }
        
        return count;
    }
}
