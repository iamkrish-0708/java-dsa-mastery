# Recursion — Lecture 1 Notes

---

## 1. What is Recursion?

A function that calls **itself** to solve a **smaller version of the same problem**.

```java
void func(input) {
    if (base case met) {        // STOP condition
        return;
    }
    // some work (optional — runs on WINDING)
    func(smaller input);        // RECURSIVE CALL
    // some work (optional — runs on UNWINDING)
}
```

**Two mandatory things:**
1. **Base Case** — condition that stops recursion. Without it → `StackOverflowError`.
2. **Recursive Case** — call self with input moving **toward** the base case.

---

## 2. The Call Stack — How Java Handles Recursive Calls

Every method call creates a **Stack Frame** on the call stack.
Each frame holds: local variables, parameters, return address.
Frames are **pushed on call**, **popped on return**.

Stack at deepest point (grows downward, top = most recent):

```
┌─────────────┐
│  func(1)    │  ← currently executing (top of stack)
├─────────────┤
│  func(2)    │
├─────────────┤
│  func(3)    │
├─────────────┤
│  main()     │  ← bottom
└─────────────┘
```

Each call **waits** for the call above it to return before it continues.

---

## 3. Winding vs Unwinding Phase

| Phase | When | What runs |
|---|---|---|
| **Winding** | Function keeps calling itself (stack builds up) | Code **before** the recursive call |
| **Unwinding** | Base case hit, stack starts popping (returns propagate back) | Code **after** the recursive call |

```java
void func(int n) {
    if (n == 0) return;
    System.out.println(n);   // WINDING  → prints 3, 2, 1
    func(n - 1);
    System.out.println(n);   // UNWINDING → prints 1, 2, 3
}
```

---

## 4. Dry Run — Print N to 1

```java
static void printNto1(int n) {
    if (n == 0) return;
    System.out.println(n);   // before call → winding
    printNto1(n - 1);
}
```
**Call:** `printNto1(3)`

```
printNto1(3) → prints 3 → calls printNto1(2)
  printNto1(2) → prints 2 → calls printNto1(1)
    printNto1(1) → prints 1 → calls printNto1(0)
      printNto1(0) → base case → RETURN ↑
    ← back to printNto1(1) → nothing after call → RETURN ↑
  ← back to printNto1(2) → nothing after call → RETURN ↑
← back to printNto1(3) → nothing after call → RETURN ↑
```

**Output:** `3  2  1`

---

## 5. Dry Run — Print 1 to N (using unwinding)

Move `println` to **after** the recursive call — it now runs on unwinding (bottom-up):

```java
static void print1toN(int n) {
    if (n == 0) return;
    print1toN(n - 1);
    System.out.println(n);   // after call → unwinding
}
```
**Call:** `print1toN(3)`

```
print1toN(3) → calls print1toN(2)
  print1toN(2) → calls print1toN(1)
    print1toN(1) → calls print1toN(0)
      print1toN(0) → base case → RETURN ↑
    ← back to print1toN(1) → prints 1
  ← back to print1toN(2) → prints 2
← back to print1toN(3) → prints 3
```

**Output:** `1  2  3`

> **Key takeaway:** Same code, same logic — only the print position changed.
> Before call = winding order. After call = reverse (unwinding) order.

---

## 6. Dry Run — Factorial

**Math:** `n! = n × (n-1)!` , `0! = 1`

```java
static int factorial(int n) {
    if (n == 0) return 1;           // base case
    return n * factorial(n - 1);    // recursive case
}
```
**Call:** `factorial(4)`

**Call Tree (winding ↓):**
```
factorial(4)
└── 4 × factorial(3)
         └── 3 × factorial(2)
                  └── 2 × factorial(1)
                           └── 1 × factorial(0)
                                        └── returns 1
```

**Values bubbling back up (unwinding ↑):**
```
factorial(0) = 1
factorial(1) = 1 × 1 = 1
factorial(2) = 2 × 1 = 2
factorial(3) = 3 × 2 = 6
factorial(4) = 4 × 6 = 24  ✓
```

**Stack at deepest point:**
```
┌──────────────────┐
│  factorial(0)    │  ← returns 1 (base case)
├──────────────────┤
│  factorial(1)    │  ← waiting, will return 1×1
├──────────────────┤
│  factorial(2)    │  ← waiting, will return 2×1
├──────────────────┤
│  factorial(3)    │  ← waiting, will return 3×2
├──────────────────┤
│  factorial(4)    │  ← waiting, will return 4×6
├──────────────────┤
│    main()        │
└──────────────────┘
```

---

## 7. How to Think About Any Recursion Problem

**3-Step Framework:**

### Step 1 — Identify the Base Case
What is the smallest input where you **know the answer directly?**
`(n == 0, n == 1, array empty, string empty, ...)`

### Step 2 — Leap of Faith
**Assume `func(n-1)` already works correctly.**
Your job is only to use that result to compute `func(n)`.
Do **NOT** trace the whole recursion in your head every time — trust it.

### Step 3 — Combine
Use the recursive result + current value to build the answer.

```
factorial(n) = n × factorial(n-1)
              ↑             ↑
          current      trust this works
```

---

## 8. Space Complexity of Recursion

- Each recursive call occupies a stack frame.
- **Space = O(depth of recursion)** = call stack height.

| Function | Depth | Space |
|---|---|---|
| `factorial(n)` | n levels | O(n) |
| `print1toN(n)` | n levels | O(n) |

> ⚠️ Java's default stack size is limited (~512KB–1MB).
> Deep recursion on large `n` → **`StackOverflowError`**
> Fix: convert to iteration using an explicit stack.

---

## 9. Recursion vs Iteration

| Use Recursion when... | Use Iteration when... |
|---|---|
| Problem has subproblem structure | Simple loops suffice |
| Tree / Graph traversal | Stack depth is a concern |
| Divide & Conquer (merge sort, binary search) | Very large `n` |
| Backtracking (permutations, maze) | Performance is critical |

---

## 10. Common Mistakes

| Mistake | Result |
|---|---|
| Forgetting the base case | `StackOverflowError` |
| Base case condition never reached | `StackOverflowError` |
| Not moving toward base case | `StackOverflowError` |
| Tracing the full tree in your head | Brain overload — use Leap of Faith |
| Mixing up winding vs unwinding | Wrong output order |

---

## 11. Quick Interview Checklist

- [ ] What is the base case?
- [ ] What does one recursive call solve? (what subproblem?)
- [ ] How do I combine the recursive result with the current step?
- [ ] Does every path hit the base case?
- [ ] Space complexity = O(recursion depth)?
