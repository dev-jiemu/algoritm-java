package src.LeetCode.Math;

import java.util.ArrayList;
import java.util.List;

// 4032. Longest Subarray With at Most K Distinct Prime Factors
// https://leetcode.com/problems/longest-subarray-with-at-most-k-distinct-prime-factors/
public class LongestSubarrayWithatMostKDistinctPrimeFactors {
    public int longestSubarray(int[] nums, int k) {
        int result = 0;
        int n = nums.length;

        List<Integer>[] primes = new List[n];
        for(int i = 0; i < n; i++) {
            primes[i] = factors(nums[i]);
        }

        int[] cnt = new int[100001]; // cnt[p] = 윈도우 안에서 소수 p를 가진 원소 수
        int distinct = 0;
        int left = 0;
        for(int right = 0; right < n; right++) {
            for(int p : primes[right]) {
                if (cnt[p] == 0) {
                    distinct++;
                }
                cnt[p]++;
            }

            while (distinct > k) {
                for(int p : primes[left]) {
                    cnt[p]--;
                    if(cnt[p] == 0) { // 내린 후에 0임?
                        distinct--;
                    }
                }
                left++;
            }

            result = Math.max(result, right - left + 1);
        }

        return result;
    }

    private List<Integer> factors(int x) {
        List<Integer> res = new ArrayList<>();
        for(int i = 2; (long) i * i <= x; i++) {
            if (x % i == 0) {
                res.add(i);
                while(x % i == 0) {
                    x /= i;
                }
            }
        }

        if (x > 1) {
            res.add(x); // 남은게 있으면 걔도 소수임
        }

        return res;
    }
}
