package src.LeetCode.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

// 150. Evaluate Reverse Polish Notation
// https://leetcode.com/problems/evaluate-reverse-polish-notation/description/?envType=study-plan-v2&envId=top-interview-150
public class EvaluateReversePolishNotation {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(String t : tokens) {
            if(isOperator(t)) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(calc(a, b, t));
            } else {
                stack.push(Integer.parseInt(t));
            }
        }

        return stack.pop();
    }

    private boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }

    private int calc(int a, int b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            default:  return a / b;   // "/"
        }
    }
}
