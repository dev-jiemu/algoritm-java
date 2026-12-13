package src.LeetCode.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

// 3542. Minimum Operations to Convert All Elements to Zero
// https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/description/
public class MinimumOperationstoConvertAllElementstoZero {
    public int minOperations(int[] nums) {
        int result = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for(int num : nums) {
            while(!stack.isEmpty() && stack.peek() > num) {
                stack.pop();
                result++;
            }

            if (num == 0) {
                continue; // 0 은 건너뜀
            }

            if (stack.isEmpty() || stack.peek() < num) {
                stack.push(num);
            }
        }

        // 끝에 원소 처리도 해줘야함
        return result + stack.size();
    }
}

