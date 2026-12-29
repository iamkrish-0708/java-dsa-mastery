package leetcode;

import java.util.ArrayDeque;

public class LC394_DecodeString {

    public String decodeString(String s) {
        ArrayDeque<Integer> numSt = new ArrayDeque<>();
        ArrayDeque<String> strSt = new ArrayDeque<>();
        int num = 0;
        StringBuilder curr = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                num = (num * 10) + (ch - '0');
            } else if (ch == '[') {
                numSt.push(num);
                strSt.push(curr.toString());
                num = 0;
                curr = new StringBuilder();
            } else if (ch == ']') {
                int k = numSt.pop();
                StringBuilder prev = new StringBuilder(strSt.pop());
                for (int i = 0; i < k; i++) {
                    prev.append(curr);
                }
                curr = prev;
            } else {
                curr.append(ch);
            }
        }
        return curr.toString();
    }

    public static void main(String[] args) {
        LC394_DecodeString sol = new LC394_DecodeString();
        String[] tests = {
            "3[a]2[bc]",
            "3[a2[c]]",
            "2[abc]3[cd]ef",
            "100[a]",
            "abc3[cd]xyz"
        };
        String[] expected = {
            "aaabcbc",
            "accaccacc",
            "abcabccdcdcdef",
            "a".repeat(100),
            "abccdcdcdxyz"
        };
        for (int i = 0; i < tests.length; i++) {
            String res = sol.decodeString(tests[i]);
            System.out.println("Test " + (i + 1) + ": " + tests[i] + " -> " + res.equals(expected[i]) + " (len=" + res.length() + ")");
        }
    }
}
