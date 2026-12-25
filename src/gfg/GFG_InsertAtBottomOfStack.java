package gfg;

import java.util.Stack;

// GeeksforGeeks - Insert an Element at the Bottom of a Stack (Stack Lecture 2 / Lec 106)
// Difficulty: Easy
// Problem: You are given a stack st of n integers and an element x. You have to insert x at
//          the bottom of the given stack.
//
// =================================================================================================
// 💡 TECHNIQUE: RECURSIVE POP + BACKTRACK PUSH (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Base case: when `st.isEmpty()`, push `x` (now at the bottom!) and return.
//     2. Pop and save `el = st.peek(); st.pop();` on the JVM call stack.
//     3. Recurse `solve(st, x)`, then push `el` back on the way up (backtracking).
//     (Building block for Reverse a Stack & Sort a Stack recursively.)
//
// Complexity:
//   - Time Complexity: O(N) — Visits every element once down and once back up.
//   - Space Complexity: O(N) — Recursion call stack space.
// =================================================================================================

public class GFG_InsertAtBottomOfStack {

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

    public Stack<Integer> insertAtBottom(Stack<Integer> st, int x) {
        solve(st, x);
        return st;
    }

    public static void main(String[] args) {
        GFG_InsertAtBottomOfStack solver = new GFG_InsertAtBottomOfStack();

        // Test 1: [4, 3, 2, 1, 8] (top=8), x = 2 -> [2, 4, 3, 2, 1, 8]
        Stack<Integer> st1 = new Stack<>();
        st1.push(4); st1.push(3); st1.push(2); st1.push(1); st1.push(8);
        System.out.println("Test 1 (insert 2): " + solver.insertAtBottom(st1, 2) + " (Expected: [2, 4, 3, 2, 1, 8])");

        // Test 2: Empty stack [], x = 5 -> [5]
        Stack<Integer> st2 = new Stack<>();
        System.out.println("Test 2 (empty, insert 5): " + solver.insertAtBottom(st2, 5) + " (Expected: [5])");
    }
}
