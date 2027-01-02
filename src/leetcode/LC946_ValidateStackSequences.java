package leetcode;

import java.util.ArrayDeque;

public class LC946_ValidateStackSequences {

    public boolean validateStackSequences(int[] pushed, int[] popped) {
        ArrayDeque<Integer> st = new ArrayDeque<>();
        int popPtr = 0;
        for (int x : pushed) {
            st.push(x);
            while (!st.isEmpty() && st.peek() == popped[popPtr]) {
                st.pop();
                popPtr++;
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        LC946_ValidateStackSequences sol = new LC946_ValidateStackSequences();
        System.out.println("Test 1: " + sol.validateStackSequences(new int[]{1, 2, 3, 4, 5}, new int[]{4, 5, 3, 2, 1}) + " (Expected: true)");
        System.out.println("Test 2: " + sol.validateStackSequences(new int[]{1, 2, 3, 4, 5}, new int[]{4, 3, 5, 1, 2}) + " (Expected: false)");
        System.out.println("Test 3: " + sol.validateStackSequences(new int[]{1, 2, 3, 4}, new int[]{2, 4, 3, 1}) + " (Expected: true)");
    }
}
