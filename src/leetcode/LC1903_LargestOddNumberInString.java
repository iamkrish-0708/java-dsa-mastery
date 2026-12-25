package leetcode;

// LeetCode #1903 - Largest Odd Number in String
// Difficulty: Easy
// Problem: You are given a string num, representing a large integer. Return the largest-valued
//          odd integer (as a string) that is a non-empty substring of num, or an empty string ""
//          if no odd integer exists.
//
// =================================================================================================
// 💡 TECHNIQUE: RIGHT-TO-LEFT SUBSTRING SCAN (1 ms ⚡) & STRINGBUILDER SCAN (14 ms)
// =================================================================================================
// - Mechanics:
//     1. Scan from the rightmost digit down to index 0.
//     2. As soon as an odd digit `(n & 1) != 0` is found, every digit to its left is included.
//     3. (Optimization: returning `num.substring(0, i + 1)` directly avoids StringBuilder + reverse.)
//
// Complexity:
//   - Time Complexity: O(N) — Single right-to-left scan.
//   - Space Complexity: O(N) — Output string/StringBuilder.
// =================================================================================================

public class LC1903_LargestOddNumberInString {

    // Approach 1: Clean Direct Substring Scan (Krish's Accepted Solve - 1 ms)
    public String largestOddNumber(String num) {
        int index = num.length() - 1;
        while (index >= 0) {
            int n = num.charAt(index) - '0';
            if ((n & 1) != 0) {
                break;
            }
            index--;
        }
        return num.substring(0, index + 1);
    }

    // Approach 2: StringBuilder + Reverse Scan (Krish's Initial Accepted Solve - 14 ms)
    public String largestOddNumberStringBuilder(String num) {
        StringBuilder sb = new StringBuilder();
        boolean flag = false;
        for (int i = num.length() - 1; i >= 0; i--) {
            int n = num.charAt(i) - '0';
            if ((n & 1) != 0 && flag == false) {
                sb.append(num.charAt(i));
                flag = true;
            } else if (flag) {
                sb.append(num.charAt(i));
            }
        }
        sb = sb.reverse();
        return sb.toString();
    }

    public static void main(String[] args) {
        LC1903_LargestOddNumberInString solver = new LC1903_LargestOddNumberInString();
        System.out.println("Test 1 (\"52\"): " + solver.largestOddNumber("52") + " (Expected: 5)");
        System.out.println("Test 2 (\"4206\"): \"" + solver.largestOddNumber("4206") + "\" (Expected: \"\")");
        System.out.println("Test 3 (\"35427\"): " + solver.largestOddNumber("35427") + " (Expected: 35427)");
    }
}
