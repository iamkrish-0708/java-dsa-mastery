/*
 * ============================================================
 *   RECURSION — LECTURE 1 NOTES
 *   Topic  : Introduction to Recursion
 *   Package: recursion
 * ============================================================
 *
 * ─────────────────────────────────────────────────────────────
 * 1. WHAT IS RECURSION?
 * ─────────────────────────────────────────────────────────────
 *
 *   A function that calls ITSELF to solve a smaller version
 *   of the same problem.
 *
 *   General structure:
 *
 *       void func(input) {
 *           if (base case met) {        ← STOP condition
 *               return;
 *           }
 *           // some work (optional)
 *           func(smaller input);        ← RECURSIVE CALL
 *           // some work (optional)
 *       }
 *
 *   Two mandatory things:
 *   1. BASE CASE  — the condition that stops recursion.
 *                   Without it → StackOverflowError (infinite recursion).
 *   2. RECURSIVE CASE — call self with a input moving TOWARD the base case.
 *
 * ─────────────────────────────────────────────────────────────
 * 2. THE CALL STACK — HOW JAVA HANDLES RECURSIVE CALLS
 * ─────────────────────────────────────────────────────────────
 *
 *   Every method call in Java creates a STACK FRAME on the call stack.
 *   The frame holds: local variables, parameters, return address.
 *   Frames are pushed on call, popped on return.
 *
 *   Visual — stack grows downward (top = most recent call):
 *
 *       ┌─────────────┐
 *       │  func(1)    │  ← currently executing (top of stack)
 *       ├─────────────┤
 *       │  func(2)    │
 *       ├─────────────┤
 *       │  func(3)    │
 *       ├─────────────┤
 *       │  main()     │  ← bottom
 *       └─────────────┘
 *
 *   Each call WAITS for the call below it to return before it continues.
 *   This "waiting" is what creates the WINDING (going down) and
 *   UNWINDING (coming back up) phases.
 *
 * ─────────────────────────────────────────────────────────────
 * 3. WINDING vs UNWINDING PHASE
 * ─────────────────────────────────────────────────────────────
 *
 *   WINDING   = function keeps calling itself (stack builds up)
 *   UNWINDING = base case hit, stack starts popping (returns propagate back)
 *
 *   Code BEFORE the recursive call runs during WINDING.
 *   Code AFTER the recursive call runs during UNWINDING.
 *
 *   Example:
 *       void func(int n) {
 *           if (n == 0) return;           // base case
 *           System.out.println(n);        // runs on WINDING  → prints 3,2,1
 *           func(n - 1);
 *           System.out.println(n);        // runs on UNWINDING → prints 1,2,3
 *       }
 *
 * ─────────────────────────────────────────────────────────────
 * 4. DRY RUN EXAMPLE 1 — Print 1 to N using recursion
 * ─────────────────────────────────────────────────────────────
 *
 *   Code:
 *       static void print(int n, int i) {
 *           if (i > n) return;
 *           System.out.println(i);
 *           print(n, i + 1);
 *       }
 *   Call: print(3, 1)
 *
 *   CALL TRACE (winding ↓, unwinding ↑):
 *
 *   print(3,1) → prints 1 → calls print(3,2)
 *     print(3,2) → prints 2 → calls print(3,3)
 *       print(3,3) → prints 3 → calls print(3,4)
 *         print(3,4) → i>n → RETURN        ← base case, unwind starts
 *       ← returns to print(3,3) → nothing after call → RETURN
 *     ← returns to print(3,2) → nothing after call → RETURN
 *   ← returns to print(3,1) → nothing after call → RETURN
 *
 *   Output: 1  2  3
 *
 *   Stack diagram at deepest point:
 *
 *       ┌────────────────┐
 *       │  print(3, 4)   │  ← hits base case here
 *       ├────────────────┤
 *       │  print(3, 3)   │
 *       ├────────────────┤
 *       │  print(3, 2)   │
 *       ├────────────────┤
 *       │  print(3, 1)   │
 *       ├────────────────┤
 *       │    main()      │
 *       └────────────────┘
 *
 * ─────────────────────────────────────────────────────────────
 * 5. DRY RUN EXAMPLE 2 — Print N to 1 (reverse) using recursion
 * ─────────────────────────────────────────────────────────────
 *
 *   Code:
 *       static void printReverse(int n) {
 *           if (n == 0) return;
 *           System.out.println(n);      // BEFORE call → winding phase
 *           printReverse(n - 1);
 *       }
 *   Call: printReverse(3)
 *
 *   CALL TRACE:
 *   printReverse(3) → prints 3 → calls printReverse(2)
 *     printReverse(2) → prints 2 → calls printReverse(1)
 *       printReverse(1) → prints 1 → calls printReverse(0)
 *         printReverse(0) → base case → RETURN
 *
 *   Output: 3  2  1
 *
 *   To print 1 to N without extra param — move print to AFTER the call:
 *
 *       static void print1toN(int n) {
 *           if (n == 0) return;
 *           print1toN(n - 1);           // recurse first
 *           System.out.println(n);      // AFTER call → unwinding phase
 *       }
 *
 *   CALL TRACE for print1toN(3):
 *   print1toN(3) → calls print1toN(2)
 *     print1toN(2) → calls print1toN(1)
 *       print1toN(1) → calls print1toN(0)
 *         print1toN(0) → base case → RETURN
 *       ← back to print1toN(1) → prints 1
 *     ← back to print1toN(2) → prints 2
 *   ← back to print1toN(3) → prints 3
 *
 *   Output: 1  2  3   ← printed during UNWINDING, bottom-up
 *
 * ─────────────────────────────────────────────────────────────
 * 6. DRY RUN EXAMPLE 3 — Factorial using recursion
 * ─────────────────────────────────────────────────────────────
 *
 *   Math: n! = n × (n-1)!   ,   0! = 1
 *
 *   Code:
 *       static int factorial(int n) {
 *           if (n == 0) return 1;           // base case
 *           return n * factorial(n - 1);    // recursive case
 *       }
 *   Call: factorial(4)
 *
 *   CALL TREE:
 *
 *       factorial(4)
 *       └── 4 × factorial(3)
 *                └── 3 × factorial(2)
 *                         └── 2 × factorial(1)
 *                                  └── 1 × factorial(0)
 *                                               └── returns 1
 *
 *   UNWINDING (values bubble back up):
 *
 *       factorial(0) = 1
 *       factorial(1) = 1 × 1 = 1
 *       factorial(2) = 2 × 1 = 2
 *       factorial(3) = 3 × 2 = 6
 *       factorial(4) = 4 × 6 = 24  ← final answer
 *
 *   Stack at deepest point:
 *
 *       ┌──────────────────┐
 *       │  factorial(0)    │  ← returns 1 (base case)
 *       ├──────────────────┤
 *       │  factorial(1)    │  ← waiting: will return 1*1
 *       ├──────────────────┤
 *       │  factorial(2)    │  ← waiting: will return 2*1
 *       ├──────────────────┤
 *       │  factorial(3)    │  ← waiting: will return 3*2
 *       ├──────────────────┤
 *       │  factorial(4)    │  ← waiting: will return 4*6
 *       ├──────────────────┤
 *       │    main()        │
 *       └──────────────────┘
 *
 * ─────────────────────────────────────────────────────────────
 * 7. HOW TO THINK ABOUT / APPROACH ANY RECURSION PROBLEM
 * ─────────────────────────────────────────────────────────────
 *
 *   3-step mental framework:
 *
 *   STEP 1 — Identify the BASE CASE
 *            What is the smallest valid input where you know the answer directly?
 *            (n==0, n==1, array empty, string empty, etc.)
 *
 *   STEP 2 — Trust the recursion (Leap of Faith)
 *            Assume func(n-1) already works correctly.
 *            Your job is only to use that result to compute func(n).
 *            Do NOT trace the whole recursion in your head every time.
 *
 *   STEP 3 — Combine
 *            Use the result of the recursive call + current value to build answer.
 *            Example: factorial(n) = n * factorial(n-1)
 *                     (you trust factorial(n-1) is correct, just multiply n)
 *
 * ─────────────────────────────────────────────────────────────
 * 8. SPACE COMPLEXITY OF RECURSION
 * ─────────────────────────────────────────────────────────────
 *
 *   Recursive calls use stack space.
 *   Space = O(depth of recursion tree)  [call stack height]
 *
 *   For linear recursion (one call per level):
 *     factorial(n) → O(n) stack space
 *     print(n)     → O(n) stack space
 *
 *   ⚠️ Java default stack size is limited (~512KB–1MB).
 *   Deep recursion on large inputs → StackOverflowError
 *   Solution for very deep cases → convert to iteration (use explicit stack)
 *
 * ─────────────────────────────────────────────────────────────
 * 9. RECURSION vs ITERATION — WHEN TO USE WHICH
 * ─────────────────────────────────────────────────────────────
 *
 *   Recursion is natural when the problem has:
 *   → Subproblem structure (problem reduces to smaller same problem)
 *   → Tree / graph traversal
 *   → Divide and Conquer (merge sort, binary search)
 *   → Backtracking (generate permutations, solve maze)
 *
 *   Iteration is better when:
 *   → Simple loops suffice (sum of array, etc.)
 *   → Stack depth is a concern (very large n)
 *
 * ─────────────────────────────────────────────────────────────
 * 10. COMMON MISTAKES
 * ─────────────────────────────────────────────────────────────
 *
 *   ✗ Forgetting the base case             → StackOverflowError
 *   ✗ Base case never reached (wrong cond) → StackOverflowError
 *   ✗ Not moving toward base case          → StackOverflowError
 *   ✗ Trying to trace full recursion tree  → brain overload; use leap of faith
 *   ✗ Confusing winding vs unwinding       → wrong order of output
 *
 * ─────────────────────────────────────────────────────────────
 * 11. QUICK INTERVIEW CHECKLIST
 * ─────────────────────────────────────────────────────────────
 *
 *   □ What is the base case?
 *   □ What does one recursive call do? (what subproblem does it solve?)
 *   □ How do I combine the recursive result with the current step?
 *   □ Does every path hit the base case?
 *   □ Space complexity = O(recursion depth)?
 *
 */

package recursion;

public class RecursionLec01_Notes {

    // ── Example 1: Print N to 1 ──────────────────────────────────────
    static void printNto1(int n) {
        if (n == 0) return;              // base case
        System.out.println(n);           // winding phase
        printNto1(n - 1);
    }

    // ── Example 2: Print 1 to N (using unwinding) ────────────────────
    static void print1toN(int n) {
        if (n == 0) return;              // base case
        print1toN(n - 1);
        System.out.println(n);           // unwinding phase → prints bottom-up
    }

    // ── Example 3: Factorial ─────────────────────────────────────────
    static int factorial(int n) {
        if (n == 0) return 1;            // base case: 0! = 1
        return n * factorial(n - 1);     // trust factorial(n-1), multiply n
    }

    public static void main(String[] args) {
        System.out.println("=== Print 3 to 1 ===");
        printNto1(3);                    // Output: 3 2 1

        System.out.println("=== Print 1 to 3 ===");
        print1toN(3);                    // Output: 1 2 3

        System.out.println("=== Factorial of 4 ===");
        System.out.println(factorial(4)); // Output: 24
    }
}
