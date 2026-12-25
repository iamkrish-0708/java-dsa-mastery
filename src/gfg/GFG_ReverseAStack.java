package gfg;

import java.util.Stack;

// GeeksforGeeks - Reverse a Stack
// Difficulty: Medium
// Problem: You are given a stack St. You have to reverse the stack using recursion without using
//          any extra loop/data structure.
//
// =================================================================================================
// 💡 TECHNIQUE: RECURSIVE POP + INSERT-AT-BOTTOM BACKTRACKING (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Pop top `el`, recursively reverse the remaining stack `reverseStack(st)`.
//     2. On the way back up, call `solve(st, el)` (insertAtBottom) so `el` sinks below all
//        already-reversed elements.
//
// Complexity:
//   - Time Complexity: O(N^2) — N recursive pops, each calling O(N) insertAtBottom.
//   - Space Complexity: O(N) — JVM recursion call stack space.
// =================================================================================================

public class GFG_ReverseAStack {

    static void solve(Stack<Integer> st, int x) {
        if (st.isEmpty()) {
            st.push(x);
            return;
        }
        int el = st.peek();
        st.pop();
        solve(st, x);
        st.push(el);
    }

    public void reverseStack(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }
        int el = st.peek();
        st.pop();
        reverseStack(st);
        solve(st, el);
    }

    public static void main(String[] args) {
        GFG_ReverseAStack solver = new GFG_ReverseAStack();

        // Test 1: [3, 2, 1, 7, 6] (top=6) -> [6, 7, 1, 2, 3]
        Stack<Integer> st1 = new Stack<>();
        st1.push(3); st1.push(2); st1.push(1); st1.push(7); st1.push(6);
        solver.reverseStack(st1);
        System.out.println("Test 1: " + st1 + " (Expected: [6, 7, 1, 2, 3])");

        // Test 2: [4, 3, 2, 1] -> [1, 2, 3, 4]
        Stack<Integer> st2 = new Stack<>();
        st2.push(4); st2.push(3); st2.push(2); st2.push(1);
        solver.reverseStack(st2);
        System.out.println("Test 2: " + st2 + " (Expected: [1, 2, 3, 4])");
    }
}
