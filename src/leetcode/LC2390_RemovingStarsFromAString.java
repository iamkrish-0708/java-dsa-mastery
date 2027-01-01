package leetcode;

import java.util.ArrayDeque;

public class LC2390_RemovingStarsFromAString {

    public String removeStars(String s) {
        ArrayDeque<Character> st = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (!st.isEmpty() && ch == '*') {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pollLast());
        }
        return sb.toString();
    }

    public String removeStarsStringBuilder(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '*' && !sb.isEmpty()) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC2390_RemovingStarsFromAString sol = new LC2390_RemovingStarsFromAString();
        String[] tests = {
            "leet**cod*e",
            "erase*****"
        };
        String[] expected = {
            "lecoe",
            ""
        };
        for (int i = 0; i < tests.length; i++) {
            String r1 = sol.removeStars(tests[i]);
            String r2 = sol.removeStarsStringBuilder(tests[i]);
            System.out.println("Test " + (i + 1) + ": \"" + r1 + "\" | sb: \"" + r2 + "\" (Expected: \"" + expected[i] + "\")");
        }
    }
}
