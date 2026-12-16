package gfg;

import java.util.ArrayList;
import java.util.Collections;

// GeeksforGeeks - Possible Words From Phone Digits
// Difficulty: Medium
// Problem: Given an array arr[] of digits (0-9), find all possible words that can be formed by
//          pressing the digits on a standard telephone keypad, returned in lexicographical order.
//          Digits 0 and 1 have no mapped letters and are skipped.
//
// =================================================================================================
// 💡 TECHNIQUE: KEYPAD BACKTRACKING WITH 0/1 SKIP + SORT (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Map digits 0..9 to {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"}.
//     2. If mapping[arr[index]] is empty (digit 0 or 1), skip it and recurse to index + 1.
//     3. For digits 2-9, append each character, recurse to index + 1, then backtrack via
//        curr.deleteCharAt(curr.length() - 1).
//     4. Only add non-empty strings at base case and sort results lexicographically.
//
// Complexity:
//   - Time Complexity: O(4^N * N) — At most 4 choices per digit plus sorting/copying.
//   - Space Complexity: O(N) Auxiliary Stack/Builder Space (excluding output list).
// =================================================================================================

public class PossibleWordsFromPhoneDigits {

    static void solve(int[] arr, int index, ArrayList<String> ans, String[] mapping, StringBuilder curr) {
        // Base case: processed all digits
        if (index >= arr.length) {
            if (curr.length() > 0) {
                ans.add(curr.toString());
            }
            return;
        }
        String mappedString = mapping[arr[index]];
        // ⭐ IF DIGIT IS 0 OR 1: Skip it and continue to the next digit!
        if (mappedString.length() == 0) {
            solve(arr, index + 1, ans, mapping, curr);
            return;
        }
        // Normal digits 2-9
        for (int i = 0; i < mappedString.length(); i++) {
            curr.append(mappedString.charAt(i));
            solve(arr, index + 1, ans, mapping, curr);
            curr.deleteCharAt(curr.length() - 1); // backtrack
        }
    }

    public ArrayList<String> possibleWords(int[] arr) {
        ArrayList<String> ans = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return ans;
        }

        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        StringBuilder curr = new StringBuilder();

        solve(arr, 0, ans, mapping, curr);
        Collections.sort(ans);
        return ans;
    }

    public static void main(String[] args) {
        PossibleWordsFromPhoneDigits solver = new PossibleWordsFromPhoneDigits();

        // Test 1: [2, 3] -> [ad, ae, af, bd, be, bf, cd, ce, cf]
        System.out.println("Test 1 [2, 3]: " + solver.possibleWords(new int[]{2, 3}));

        // Test 2: [2, 0, 3] (skip 0) -> [ad, ae, af, bd, be, bf, cd, ce, cf]
        System.out.println("Test 2 [2, 0, 3]: " + solver.possibleWords(new int[]{2, 0, 3}));

        // Test 3: [0, 1] -> []
        System.out.println("Test 3 [0, 1]: " + solver.possibleWords(new int[]{0, 1}));
    }
}
