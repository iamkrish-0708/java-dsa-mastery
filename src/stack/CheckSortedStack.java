package stack;

import java.util.ArrayDeque;
import java.util.Deque;

// Lecture 107 - Check Sorted Stack
// Difficulty: Medium
// Problem: Given a stack of integers, determine if the stack is sorted in ascending order from
//          top to bottom (smallest element at top, every element <= the element directly below it).
//
// Constraints:
//   1. No loops (for / while) allowed — must use recursion.
//   2. Restore the original stack back to its initial state after checking.

public class CheckSortedStack {

    static boolean solve(Deque<Integer> st){
        if(st.size() <= 1){
            return true;
        }
        int el1 = st.peek();
        st.pop();
        int el2 = st.peek();
        boolean case1 = (el2 > el1);
        boolean restCase = solve(st);
        st.push(el1);
        boolean finalAns = restCase && case1;
        return finalAns;
    }
    public static boolean isSorted(Deque<Integer> st) {

        return solve(st);
    }

    public static void main(String[] args) {
        // Test 1: top = 1, bottom = 5 -> true (1 <= 2 <= 3 <= 4 <= 5)
        Deque<Integer> st1 = new ArrayDeque<>();
        st1.push(5);
        st1.push(4);
        st1.push(3);
        st1.push(2);
        st1.push(1);
        System.out.println("Test 1 (Expected: true): " + isSorted(st1) + " | Stack after: " + st1);

        // Test 2: top = 3, bottom = 1 -> false
        Deque<Integer> st2 = new ArrayDeque<>();
        st2.push(1);
        st2.push(2);
        st2.push(3);
        System.out.println("Test 2 (Expected: false): " + isSorted(st2) + " | Stack after: " + st2);

        // Test 3: Single element [42] -> true
        Deque<Integer> st3 = new ArrayDeque<>();
        st3.push(42);
        System.out.println("Test 3 (Expected: true): " + isSorted(st3) + " | Stack after: " + st3);
    }
}
