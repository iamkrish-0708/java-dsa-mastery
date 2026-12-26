package leetcode;

// LeetCode #844 - Backspace String Compare
// Difficulty: Easy
// Problem: Given two strings s and t, return true if they are equal when both are typed into
//          empty text editors. '#' means a backspace character.
//
// =================================================================================================
// 💡 TECHNIQUE: STRINGBUILDER AS STACK SIMULATION (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Helper `solve(str)` simulates typing into a `StringBuilder` stack:
//        - Normal character -> `sb.append(ch)`.
//        - `'#'` -> if `!sb.isEmpty()`, pop last character via `sb.deleteCharAt(sb.length() - 1)`.
//     2. Compare `solve(s).equals(solve(t))`.
//
// Complexity:
//   - Time Complexity: O(M + N) — Linear pass over both strings.
//   - Space Complexity: O(M + N) — StringBuilder buffers.
// =================================================================================================

public class LC844_BackspaceStringCompare {

    static String solve(String str) {
        StringBuilder sb = new StringBuilder();
        int index = 0;
        while (index < str.length()) {
            char ch = str.charAt(index);
            if (ch != '#') {
                sb.append(ch);
            } else {
                if (!sb.isEmpty()) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
            index++;
        }
        return sb.toString();
    }

    // Krish's Accepted Solve
    public boolean backspaceCompare(String s, String t) {
        String str1 = solve(s);
        String str2 = solve(t);
        return str1.equals(str2);
    }

    public static void main(String[] args) {
        LC844_BackspaceStringCompare solver = new LC844_BackspaceStringCompare();
        System.out.println("Test 1 (\"ab#c\", \"ad#c\"): " + solver.backspaceCompare("ab#c", "ad#c") + " (Expected: true)");
        System.out.println("Test 2 (\"ab##\", \"c#d#\"): " + solver.backspaceCompare("ab##", "c#d#") + " (Expected: true)");
        System.out.println("Test 3 (\"a#c\", \"b\"): " + solver.backspaceCompare("a#c", "b") + " (Expected: false)");
    }
}
