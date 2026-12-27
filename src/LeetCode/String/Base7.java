package src.LeetCode.String;

// 504. Base 7
// https://leetcode.com/problems/base-7/description/
public class Base7 {
    // return Integer.toString(num, 0);
    public String convertToBase7(int num) {
        if (num == 0) {
            return "0";
        }

        boolean negative = num < 0;
        num = Math.abs(num);

        StringBuilder sb = new StringBuilder();

        while(num > 0) {
            int result = num % 7;
            sb.append(result);
            num /= 7;
        }

        if (negative) {
            sb.append("-");
        }

        return sb.reverse().toString();
    }
}
