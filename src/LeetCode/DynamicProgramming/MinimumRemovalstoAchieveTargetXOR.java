package src.LeetCode.DynamicProgramming;

import java.util.Arrays;

// 3877. Minimum Removals to Achieve Target XOR
// https://leetcode.com/problems/minimum-removals-to-achieve-target-xor/
public class MinimumRemovalstoAchieveTargetXOR {
    public int minRemovals(int[] nums, int target) {
        // XOR 범위
        int size = 1 << 14;

        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for(int num : nums) {
            int[] next = dp.clone();

            for(int x = 0; x < size; x++) {
                if(dp[x] == -1) {
                    continue;
                }

                int nx = x ^ num;                           // num을 남기면 XOR이 nx가 됨
                next[nx] = Math.max(next[nx], dp[x] + 1);   // 개수는 1 늘어남
            }
            dp = next;
        }

        return dp[target] == -1 ? -1 : nums.length - dp[target];
    }
}
