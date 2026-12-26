package leetcode;

import java.util.ArrayList;

// LeetCode #682 - Baseball Game
// Difficulty: Easy
// Problem: You are keeping the scores for a baseball game with strange rules. At the beginning of
//          the game, you start with an empty record. Given a list of strings operations, apply
//          integer, '+', 'D', and 'C' operations and return the sum of all scores on the record.
//
// =================================================================================================
// 💡 TECHNIQUE: ARRAYLIST AS STACK SIMULATION (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Use `ArrayList<Integer> record` so accessing both the last (`size - 1`) and second-last
//        (`size - 2`) elements for `'+'` is direct O(1) random access.
//     2. Handle `"C"` (remove last), `"D"` (add `2 * last`), `"+"` (add sum of last two), and
//        integer strings (`Integer.parseInt(op)`).
//     3. Sum all remaining scores in `record`.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through operations + final sum.
//   - Space Complexity: O(N) — Record list.
// =================================================================================================

public class LC682_BaseballGame {

    // Krish's Accepted Solve
    public int calPoints(String[] operations) {
        ArrayList<Integer> record = new ArrayList<>();
        for (int i = 0; i < operations.length; i++) {
            String op = operations[i];

            if (op.equals("C")) {
                if (!record.isEmpty()) {
                    record.remove(record.size() - 1);
                }
            } else if (op.equals("D")) {
                if (!record.isEmpty()) {
                    int score = 2 * record.get(record.size() - 1);
                    record.add(score);
                }
            } else if (op.equals("+")) {
                int val1 = (record.size() < 2) ? 0 : record.get(record.size() - 2);
                int val2 = (record.size() < 1) ? 0 : record.get(record.size() - 1);
                record.add(val1 + val2);
            } else {
                int x = Integer.parseInt(op);
                record.add(x);
            }
        }

        int finalScore = 0;
        for (int val : record) {
            finalScore += val;
        }
        return finalScore;
    }

    public static void main(String[] args) {
        LC682_BaseballGame solver = new LC682_BaseballGame();
        System.out.println("Test 1: " + solver.calPoints(new String[]{"5", "2", "C", "D", "+"}) + " (Expected: 30)");
        System.out.println("Test 2: " + solver.calPoints(new String[]{"5", "-2", "4", "C", "D", "9", "+", "+"}) + " (Expected: 27)");
        System.out.println("Test 3: " + solver.calPoints(new String[]{"1", "C"}) + " (Expected: 0)");
    }
}
