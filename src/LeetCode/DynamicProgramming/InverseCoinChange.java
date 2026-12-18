package src.LeetCode.DynamicProgramming;

import java.util.ArrayList;
import java.util.List;

// 3592. Inverse Coin Change
// https://leetcode.com/problems/inverse-coin-change/description/
public class InverseCoinChange {
    public List<Integer> findCoins(int[] numWays) {
        List<Integer> coins = new ArrayList<>();

        int n = numWays.length;
        int[] dp = new int[n + 1];
        dp[0] = 1;

        for(int i = 1; i <= n; i++) {
            int diff = numWays[i - 1] - dp[i];

            if (diff == 0) {
                continue;
            }
            if (diff != 1) {
                return new ArrayList<>(); // 1 이 아니면 성립이 안됨
            }

            coins.add(i);
            for(int j = i; j <= n; j++) { // dp 갱신
                dp[j] += dp[j - i];
            }
        }

        return coins;
    }
}
