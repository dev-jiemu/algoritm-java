package src.LeetCode.TwoPointers;

// 28. Find the Index of the First Occurrence in a String
// https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/description/?envType=study-plan-v2&envId=top-interview-150
public class FindtheIndexoftheFirstOccurrenceinaString {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();

        for(int left = 0; left <= n - m; left++) {
            int right = 0;
            while(right < m && haystack.charAt(left + right) == needle.charAt(right)) {
                right++;
            }

            if (right == m) {
                return left;
            }
        }

        return -1;
    }
}
