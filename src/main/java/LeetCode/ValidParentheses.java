package LeetCode;
/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
 */

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ValidParentheses {
    static void main() {
        System.out.println(ValidParentheses.isValid("["));
    }

    public static boolean isValid(String s) {
        Stack<Character> queue = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                queue.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (queue.isEmpty()) {
                    return false;
                } else if (queue.peek() == '(' && c == ')' ||
                        (queue.peek() == '[' && c == ']') ||
                        (queue.peek() == '{' && c == '}')) {
                    queue.pop();
                } else  {
                    return false;
                }
            }
        }
        return queue.isEmpty();
    }
}
