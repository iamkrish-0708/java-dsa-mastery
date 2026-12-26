package stack;

import java.util.ArrayDeque;
import java.util.Deque;

// Lecture 108 - Sorted Insert in a Stack
// Difficulty: Medium
// Problem: Given a stack of integers sorted in ascending order (smallest element at the top),
//          insert a given integer x into the stack while maintaining its sorted order.
//
// Constraints:
//   1. No loops (for / while) allowed — must use recursion and standard stack operations only.

public class SortedInsertStack {
    static void solve(Deque<Integer> st, int x){
        if(st.isEmpty()){
            st.push(x);
            return;
        }
        int el = st.peek();
        if(el >= x){
            st.push(x);
            return;
        }
        st.pop();
        solve(st,x);
        st.push(el);
    }
    public static void sortedInsert(Deque<Integer> st, int x) {
        solve(st,x);
    }

    public static void main(String[] args) {
        // Test 1: top = 1, bottom = 5 ([1, 2, 4, 5]), insert 3 -> [1, 2, 3, 4, 5]
        Deque<Integer> st1 = new ArrayDeque<>();
        st1.push(5);
        st1.push(4);
        st1.push(2);
        st1.push(1);
        sortedInsert(st1, 3);
        System.out.println("Test 1 (insert 3): " + st1 + " (Expected: [1, 2, 3, 4, 5])");

        // Test 2: insert 0 (new smallest) -> [0, 1, 2, 4, 5]
        sortedInsert(st1, 0);
        System.out.println("Test 2 (insert 0): " + st1 + " (Expected: [0, 1, 2, 3, 4, 5])");

        // Test 3: Empty stack, insert 7 -> [7]
        Deque<Integer> st2 = new ArrayDeque<>();
        sortedInsert(st2, 7);
        System.out.println("Test 3 (empty, insert 7): " + st2 + " (Expected: [7])");
    }
}
