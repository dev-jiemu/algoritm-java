package src.LeetCode.Array;

import java.util.Arrays;

// 3011. Find if Array Can Be Sorted
// https://leetcode.com/problems/find-if-array-can-be-sorted/description/
public class FindifArrayCanBeSorted {
    // 비트 같은 구간 찾아서 부분정렬 하기
//    public boolean canSortArray(int[] nums) {
//        int n = nums.length;
//        int i = 0;
//
//        while(i < n) {
//            int bit = Integer.bitCount(nums[i]);
//            int j = i;
//            while (j < n && Integer.bitCount(nums[j]) == bit) {
//                j++;
//            }
//
//            // 구간 찾아서 부분정렬
//            Arrays.sort(nums, i, j);
//            i = j;
//        }
//
//        for(i = 1; i < n; i++) {
//            if(nums[i - 1] > nums[i]) {
//                return false;
//            }
//        }
//
//        return true;
//    }
    // 투포인터 개념으로 min, max 만 찾으면?
    public boolean canSortArray(int[] nums) {
        int n = nums.length;
        int i = 0;

        // 이전 구간의 최대값 저장
        int prevMax = Integer.MIN_VALUE;

        while(i < n) {
            int bit = Integer.bitCount(nums[i]);
            int min = nums[i];
            int max = nums[i];
            int j = i;

            while(j < n && Integer.bitCount(nums[j]) == bit) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                j++;
            }

            if (min < prevMax) { // 이전 구간의 최대값보다 작은값이 지금 있으면 불가능임
                return false;
            }

            prevMax = max;
            i = j;
        }

        return true;
    }
}
