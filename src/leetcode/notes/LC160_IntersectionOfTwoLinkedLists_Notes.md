# LeetCode #160 — Intersection of Two Linked Lists (Lecture 91 Notes)

> **Core Takeaway:** Two singly linked lists intersect if and only if they share the **exact same `ListNode` reference (`a == b`)**—never compare `.val`!

---

## 1. Why This "Easy" Feels Like a Medium
- Different lists can have **different lengths before the intersection** (e.g., `A` has 2 nodes before `8`, `B` has 3 nodes before `8`).
- If you start walking `headA` and `headB` together at speed 1, `a` reaches `8` in 2 steps while `b` is still at `1`, so `a == b` never matches unless you align them first!

---

## 2. Approaches Comparison

### Approach A: Brute Force (`HashSet<ListNode>`)
- Walk `headA` and store every `ListNode` reference in a `HashSet<ListNode>`.
- Walk `headB` and return the first node already present in the set.
- **Complexity:** $\mathcal{O}(M + N)$ Time, $\mathcal{O}(M)$ Space.

### Approach B: Parallel Walk + Extra-Length Alignment ($\mathcal{O}(1)$ Space — Implemented Solve)
1. **Race `a` and `b` together** until one hits `null`.
2. **Measure the overhang (`extraLen`):**
   - If `a == null`, `B` is longer → count how many steps `b` has left (`extraLen`), then advance `headB` by `extraLen`.
   - Else (`b == null`), `A` is longer → count `a`'s remaining steps (`extraLen`), then advance `headA` by `extraLen`.
3. **Lockstep comparison:** Now `headA` and `headB` are the **exact same distance from the tail** (and from the intersection node). Walk `a` and `b` together until `a == b` (or both hit `null` → return `null`).
- **Complexity:** $\mathcal{O}(M + N)$ Time, $\mathcal{O}(1)$ Auxiliary Space.

### Approach C: Two-Pointer Switching Trick (Good to Recognize)
- Maintain `a = headA`, `b = headB`. On each step:
  - `a = (a == null) ? headB : a.next;`
  - `b = (b == null) ? headA : b.next;`
- Why it works: Both pointers travel `lenA + lenB` total steps, so after switching lists once, the length difference cancels out automatically—they either meet at the intersection node or both become `null` at the same time.
- **Complexity:** $\mathcal{O}(M + N)$ Time, $\mathcal{O}(1)$ Space.

---

## 3. Common Mistakes to Avoid
1. **Comparing `a.val == b.val` instead of `a == b`:** Two distinct nodes can have the same value (`1` in Example 1!) without being the intersection node.
2. **Mutating the lists:** The problem forbids modifying the input lists (don't reverse or break `.next`).
3. **Forgetting the `null` return when disjoint:** Both `a` and `b` reach `null` cleanly if there is no intersection.
