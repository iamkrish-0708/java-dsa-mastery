package leetcode;

import java.util.ArrayDeque;

public class LC1021_RemoveOutermostParentheses {

    public String removeOuterParentheses(String s) {
        int[] arr = new int[s.length()];
        int open = 0;
        int close = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                if (open == 0) {
                    arr[i] = 1;
                }
                open++;
            } else {
                close++;
                if (open == close) {
                    arr[i] = 1;
                    open = 0;
                    close = 0;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (arr[i] == 1) {
                continue;
            }
            sb.append(s.charAt(i));
        }
        String ans = sb.toString();
        if (ans.equals(s)) {
            return "";
        }
        return ans;
    }

    public String removeOuterParenthesesStack(String s) {
        ArrayDeque<Integer> st = new ArrayDeque<>();
        int open = 0;
        int close = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                if (open == 0) {
                    st.push(i);
                }
                open++;
            } else {
                close++;
                if (open > 1 && open == close) {
                    st.push(i);
                    open = 0;
                    close = 0;
                } else if (open == 1 && close == 1) {
                    st.push(i);
                    open = 0;
                    close = 0;
                }
            }
        }
        if (st.isEmpty()) {
            return "";
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!st.isEmpty() && st.peekLast() == i) {
                st.pollLast();
                continue;
            }
            ans.append(s.charAt(i));
        }
        return ans.toString();
    }

    public String removeOuterParenthesesDepth(String s) {
        StringBuilder ans = new StringBuilder();
        int depth = 0;
        // skips outer parens in single pass
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (depth > 0) {
                    ans.append(ch);
                }
                depth++;
            } else {
                depth--;
                if (depth > 0) {
                    ans.append(ch);
                }
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        LC1021_RemoveOutermostParentheses sol = new LC1021_RemoveOutermostParentheses();
        String[] tests = {
            "(()())(())",
            "(()())(())(()(()))",
            "()()"
        };
        String[] expected = {
            "()()()",
            "()()()()(())",
            ""
        };
        for (int i = 0; i < tests.length; i++) {
            String r1 = sol.removeOuterParentheses(tests[i]);
            String r2 = sol.removeOuterParenthesesStack(tests[i]);
            String r3 = sol.removeOuterParenthesesDepth(tests[i]);
            System.out.println("Test " + (i + 1) + ": \"" + r1 + "\" | stack: \"" + r2 + "\" | depth: \"" + r3 + "\" (Expected: \"" + expected[i] + "\")");
        }
    }
}
