package leetcode;

// LeetCode #1678 - Goal Parser Interpretation
// Difficulty: Easy
// Problem: You own a Goal Parser that can interpret a string command.
//          The command consists of an alphabet of "G", "()" and/or "(al)" in some order.
//          The Goal Parser will interpret "G" as the string "G", "()" as the string "o", and "(al)" as the string "al".
//          The interpreted strings are then concatenated in the original order.
//          Given the string command, return the Goal Parser's interpretation of command.
//
// =================================================================================================
// 💡 TECHNIQUE: SINGLE-PASS CHARACTER-LEVEL PARSING (KRISH'S SOLVE - 1 ms ⚡)
// =================================================================================================
// - Mechanics & Insight:
//     1. Only three valid tokens exist: "G", "()", and "(al)".
//     2. Notice that the characters inside "(al)" are simply 'a' and 'l' wrapped in parentheses!
//     3. Single Linear Scan with StringBuilder:
//        - If current char is ')' and previous char was '(': it's "()" -> append 'o'.
//        - Else if current char is neither '(' nor ')': it's 'G', 'a', or 'l' -> append directly!
//        - All '(' and remaining ')' are naturally ignored.
//     4. Safe Indexing: A valid command never starts with ')', so command.charAt(i - 1) is always safe.
//
// Complexity:
//   - Time Complexity: O(N) — Single linear pass over command of length N.
//   - Space Complexity: O(N) Auxiliary Space — for StringBuilder output.
// =================================================================================================

public class LC1678_GoalParserInterpretation {

    // Approach 1: Character-Level Single-Pass Parser (Krish's Accepted Solve - 1 ms)
    public String interpret(String command) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < command.length(); i++) {
            char ch = command.charAt(i);
            if (ch == ')' && command.charAt(i - 1) == '(') {
                sb.append('o');
                continue;
            }
            if (ch != ')' && ch != '(') {
                sb.append(ch);
                continue;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC1678_GoalParserInterpretation solver = new LC1678_GoalParserInterpretation();

        // Test 1: "G()(al)" -> "Goal"
        System.out.println("Test 1 (\"G()(al)\"): " + solver.interpret("G()(al)") + " (Expected: \"Goal\")");

        // Test 2: "G()()()()(al)" -> "Gooooal"
        System.out.println("Test 2 (\"G()()()()(al)\"): " + solver.interpret("G()()()()(al)") + " (Expected: \"Gooooal\")");

        // Test 3: "(al)G(al)()()G" -> "alGalooG"
        System.out.println("Test 3 (\"(al)G(al)()()G\"): " + solver.interpret("(al)G(al)()()G") + " (Expected: \"alGalooG\")");
    }
}
