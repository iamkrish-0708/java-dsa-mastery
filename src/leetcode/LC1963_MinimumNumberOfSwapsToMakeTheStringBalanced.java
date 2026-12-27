package leetcode;

// LeetCode #1963 - Minimum Number of Swaps to Make the String Balanced
// Difficulty: Medium
// Problem: You are given a 0-indexed string s of even length n. The string consists of exactly
//          n / 2 opening brackets '[' and n / 2 closing brackets ']'. Return the minimum number
//          of swaps to make s balanced.
//
// =================================================================================================
// 💡 TECHNIQUE: O(1) SPACE BRACKET CANCELLATION + REVERSALS/2 INSIGHT (KRISH'S SOLVE)
// =================================================================================================
// - Why `reversals / 2` Works Mathematically:
//     1. Since `s` has equal numbers of '[' and ']', cancelling all valid `[]` pairs ALWAYS leaves
//        `open == close == k` unmatched brackets of the form `]]]...[[[` (k ']'s then k '['s).
//     2. In GFG Count the Reversals, `reversals = (open + 1)/2 + (close + 1)/2 = 2 * ((k + 1)/2)`.
//     3. One swap fixes BOTH a ']' and a '[' simultaneously (and resolves up to 2 unmatched pairs
//        at once, e.g. `]][[` -> `[][]` in 1 swap), so `minSwaps = (k + 1)/2 = reversals / 2`!
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through s.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC1963_MinimumNumberOfSwapsToMakeTheStringBalanced {

    // Krish's Accepted Solve (O(N) Time, O(1) Space)
    public int minSwaps(String s) {
        int open = 0;
        int close = 0;
        for (char ch : s.toCharArray()) {
            if (ch == ']' && open > 0) {
                open--;
            } else {
                if (ch == '[') {
                    open++;
                } else if (ch == ']') {
                    close++;
                }
            }
        }
        int reversals = ((open + 1) / 2) + ((close + 1) / 2);
        return reversals / 2;
    }

    public static void main(String[] args) {
        LC1963_MinimumNumberOfSwapsToMakeTheStringBalanced solver =
                new LC1963_MinimumNumberOfSwapsToMakeTheStringBalanced();

        System.out.println("Test 1 (\"][][\"): " + solver.minSwaps("][][") + " (Expected: 1)");
        System.out.println("Test 2 (\"]]][[[ \"): " + solver.minSwaps("]]][[[") + " (Expected: 2)");
        System.out.println("Test 3 (\"[]\"): " + solver.minSwaps("[]") + " (Expected: 0)");
    }
}
