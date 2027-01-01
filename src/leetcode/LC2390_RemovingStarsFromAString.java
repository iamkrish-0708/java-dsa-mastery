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
            String res = sol.removeStars(tests[i]);
            System.out.println("Test " + (i + 1) + ": \"" + tests[i] + "\" -> \"" + res + "\" (Expected: \"" + expected[i] + "\")");
        }
    }
}
