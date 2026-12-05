package leetcode;

// LeetCode #1108 - Defanging an IP Address
// Difficulty: Easy
// Problem: Given a valid (IPv4) IP address, return a defanged version of that IP address.
//          A defanged IP address replaces every period "." with "[.]".
//
// =================================================================================================
// 💡 TECHNIQUE: SINGLE-PASS STRINGBUILDER SUBSTITUTION (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics:
//     1. Initialize a StringBuilder sb to avoid O(N^2) immutable String concatenation.
//     2. Traverse address character by character:
//        - If ch == '.': append "[.]".
//        - Else: append ch directly.
//     3. Return sb.toString().
//
// Complexity:
//   - Time Complexity: O(N) — Single linear pass over the IP string of length N.
//   - Space Complexity: O(N) Auxiliary Space — for StringBuilder output.
// =================================================================================================

public class LC1108_DefangingAnIPAddress {

    // Approach 1: Single-Pass StringBuilder Substitution (Krish's Accepted Solve - 0 ms Beats 100%)
    public String defangIPaddr(String address) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < address.length(); i++) {
            char ch = address.charAt(i);
            if (ch == '.') {
                sb.append("[.]");
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC1108_DefangingAnIPAddress solver = new LC1108_DefangingAnIPAddress();

        // Test 1: "1.1.1.1" -> "1[.]1[.]1[.]1"
        System.out.println("Test 1: " + solver.defangIPaddr("1.1.1.1") + " (Expected: \"1[.]1[.]1[.]1\")");

        // Test 2: "255.100.50.0" -> "255[.]100[.]50[.]0"
        System.out.println("Test 2: " + solver.defangIPaddr("255.100.50.0") + " (Expected: \"255[.]100[.]50[.]0\")");
    }
}
