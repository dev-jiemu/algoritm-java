package src.LeetCode.Math;

// 3959. Check Good Integer
// https://leetcode.com/problems/check-good-integer/description/
public class CheckGoodInteger {
    public boolean checkGoodInteger(int n) {
        int digit = 0;
        int square = 0;

        while(n > 0) {
            int d = n % 10;
            digit += d;
            square += d * d;
            n /= 10;
        }

        return square - digit >= 50;
    }
}
