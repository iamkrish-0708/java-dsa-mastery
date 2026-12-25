# Stack — Lecture 106 Notes (Basic Stack Recursion & Bracket Problems)

> **Core Recursive Pattern:** Because a Stack only exposes `top`, recursion lets us temporarily pop elements onto the **JVM call stack**, perform an action when we hit a target depth/empty stack, and **push popped elements back** while unwinding!

---

## 1. The Save-Pop-Recurse-Restore Template

Whenever you need to inspect or modify deeper inside a stack **without destroying it**, follow this 4-step template:

```java
// 1. Base case (empty stack or target count reached)
// 2. Save & pop: int el = stack.pop();
// 3. Recurse deeper
// 4. Restore on the way back up: stack.push(el);
```

- **Gotcha:** If you skip Step 4 (`stack.push(el)` after the recursive call), functions like `middleOfStack` or `traverse` **permanently empty** the popped portion of the stack!

---

## 2. Core Lecture 106 Problems

### A. Middle Element of a Stack
- **Idea:** Track `count` starting at `0` against `size = stack.size()`.
- **Base case:** When `count == size / 2`, `return stack.peek();`.
- **Recursive step:** Save `el = stack.pop()`, recurse with `count + 1`, then **restore `stack.push(el)`** before returning the middle value.
- **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Call Stack Space.

### B. Insert an Element at the Bottom (`GFG Insert at Bottom`)
- **Idea:** Pop everything until `stack.isEmpty()`, push `x` at the bottom, then push all saved elements back on the way up.
- **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Call Stack Space.

### C. Reverse a Stack (`GFG Reverse a Stack`)
| Approach | Idea | Time | Space |
| :--- | :--- | :---: | :---: |
| **Using Extra Stack** | Pop from `oldStack` and push to `newStack` | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ extra stack |
| **In-Place Recursion** | Pop `el`, `reverse(st)`, then call `insertAtBottom(st, el)` on unwind | $\mathcal{O}(N^2)$ | $\mathcal{O}(N)$ call stack only |

### D. Bracket & Expression Problems
1. **Valid Parentheses (`LC 20`):**
   - Push openers `(`, `{`, `[`.
   - On closer: check `!st.isEmpty()`, match `st.peek()`, and `st.pop()`.
   - Finally `return st.isEmpty();` (catches leftover openers like `"((("`).
2. **Check Redundant Brackets (`GFG`):**
   - Push **openers + operators** (`+`, `-`, `*`, `/`)—ignore operands (`a`, `b`, etc.).
   - On closer: if `st.peek()` is immediately an opener → no operator inside → **redundant (`true`)**.
   - Else pop `while (!st.isEmpty())` until the matching opener is popped!
   - *(Classic bug to watch: `while (!st.isEmpty())`, NOT `while (st.isEmpty())`!)*
