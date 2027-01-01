package leetcode;

import java.util.ArrayDeque;

public class LC402_RemoveKDigits {

    public String removeKdigits(String num, int k) {
        if (k == num.length()) {
            return "0";
        }
        ArrayDeque<Character> st = new ArrayDeque<>();
        for (char ch : num.toCharArray()) {
            while (!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }
            st.push(ch);
        }
        // handles edge case where string is in ascending order
        while (k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }
        // handles edge case where string has leading 0s
        while (!st.isEmpty() && st.peekLast() == '0') {
            st.pollLast();
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pollLast());
        }
        if (sb.length() == 0) {
            return "0";
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC402_RemoveKDigits sol = new LC402_RemoveKDigits();
        String[] nums = {"1432219", "10200", "10", "12345", "112"};
        int[] ks = {3, 1, 2, 2, 1};
        String[] expected = {"1219", "200", "0", "123", "11"};
        for (int i = 0; i < nums.length; i++) {
            String res = sol.removeKdigits(nums[i], ks[i]);
            System.out.println("Test " + (i + 1) + ": \"" + nums[i] + "\", k=" + ks[i] + " -> \"" + res + "\" (Expected: \"" + expected[i] + "\")");
        }
    }
}
