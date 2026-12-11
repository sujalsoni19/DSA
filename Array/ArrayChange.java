package leetcode.Array;

import java.util.HashMap;

// lc 2295. Replace Elements in an Array
// potd 10 december 2026



public class ArrayChange {

    // brute force: 0(n*m) where n is the length of nums and m is the length of operations

    // static int[] arrayChange(int[] nums, int[][] operations) {
    // for(int i=0; i<operations.length; i++){
    // int index = findKey(nums,operations[i][0]);
    // nums[index] = operations[i][1];
    // }
    // return nums;
    // }

    // static int findKey(int[] arr, int element){
    // for(int i=0; i<arr.length; i++){
    // if(arr[i] == element) return i;
    // }
    // return -1;
    // }

    //optimal solution: 0(n+m) where n is the length of nums and m is the length of operations due to the use of hashmap
    //index is value, and key is the elemnent in the array

    static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int index = map.get(operations[i][0]);
            nums[index] = operations[i][1];

            map.remove(index);
            map.put(operations[i][1], index);
        }
        return nums;
    }
}
