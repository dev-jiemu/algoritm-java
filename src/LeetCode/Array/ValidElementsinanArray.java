package src.LeetCode.Array;

import java.util.ArrayList;
import java.util.List;

// 3912. Valid Elements in an Array
// https://leetcode.com/problems/valid-elements-in-an-array/description/
public class ValidElementsinanArray {
    public List<Integer> findValidElements(int[] nums) {
        List<Integer> result = new ArrayList<>();

        int n = nums.length;
        boolean[] valid = new boolean[n];

        // default setting
        valid[0] = true;
        valid[n - 1] = true;

        int leftMax = nums[0];
        for(int i = 1; i < n; i++) {
            if(nums[i] > leftMax) {
                valid[i] = true;
                leftMax = nums[i];
            }
        }

        int rightMax = nums[n - 1];
        for(int i = n - 2; i >= 0; i--) {
            if(nums[i] > rightMax) {
                valid[i] = true;
                rightMax = nums[i];
            }
        }

        for(int i = 0; i < n; i++) {
            if(valid[i]) {
                result.add(nums[i]);
            }
        }

        return result;
    }
}
