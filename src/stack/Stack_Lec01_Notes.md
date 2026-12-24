# Stack — Lecture 105 Notes (Fundamentals, Array & Linked List Implementations)

> **Core Principle:** **LIFO** (*Last-In, First-Out*) — the last element pushed onto the stack is always the first one popped off. All core operations (`push`, `pop`, `peek`, `isEmpty`, `size`) should run in **$\mathcal{O}(1)$ time**.

---

## 1. Core Stack Operations & Edge Cases

| Operation | Behavior | Edge Case / Guard |
| :--- | :--- | :--- |
| **`push(x)`** | Insert `x` at the top | **Stack Overflow** if fixed-capacity array is full (`top >= capacity - 1`) |
| **`pop()`** | Remove (and usually return) the top element | **Stack Underflow** if stack is empty (`top < 0` or `head == null`) |
| **`peek()`** | Return the top element without removing it | Empty check (`top < 0` / `head == null`) |
| **`getSize()`** | Return number of elements currently in stack | `top + 1` (array) or `size` counter (linked list) |
| **`isEmpty()`** | Return `true` if stack has 0 elements | `top < 0` (array) or `head == null` (linked list) |

---

## 2. Modern Java Stack (`ArrayDeque` vs Legacy `Stack`)

In Java interviews and production code, **prefer `Deque` + `ArrayDeque`** over the legacy `java.util.Stack` class:

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(10);      // O(1)
stack.peek();        // O(1) -> 10 (returns null if empty, unlike Stack.peek() which throws)
stack.pop();         // O(1) -> 10 (throws NoSuchElementException if empty)
stack.size();        // O(1)
stack.isEmpty();     // O(1)
```

- **Why `ArrayDeque` > `Stack`?**
  - `java.util.Stack` extends `Vector` (Java 1.0), so **every method is `synchronized`**—unnecessary locking overhead in single-threaded code.
  - `ArrayDeque` is backed by a resizable circular array, has **better cache locality**, no synchronization overhead, and is the official recommendation in the Java Collections Framework docs.

---

## 3. Implementation 1: Fixed-Size Array (`MyStack`)

- Maintain `int[] arr`, `int capacity`, and `int top = -1`.
- **`push(val)`:** If `top >= capacity - 1` → `"Stack Overflow !"`; else `arr[++top] = val;`.
- **`pop()`:** If `top < 0` → `"Stack Underflow !"`; else `top--;`.
- **`peek()`:** If `top < 0` → empty; else return `arr[top]`.
- **`getSize()`:** `top + 1`.
- **`traverse()`:** Walk `index = top` down to `0` to print top-to-bottom.
- **Pros:** $\mathcal{O}(1)$ all operations, cache-friendly, zero per-node pointer overhead.
- **Cons:** Fixed `capacity` (unless resized dynamically like `ArrayList` / `ArrayDeque`).

---

## 4. Implementation 2: Linked List (`StackLL`)

### Tail-Based vs. Head-Based Design (Important!)
| Design | `push()` | `pop()` | `peek()` | Notes |
| :--- | :---: | :---: | :---: | :--- |
| **Tail-Based (`head` -> ... -> `top`)** | $\mathcal{O}(1)$ | **$\mathcal{O}(N)$** | $\mathcal{O}(1)$ | `pop()` must walk from `head` to `top`'s predecessor (`while (temp.next != top)`)! |
| **Head-Based (`top` = `head`)** | **$\mathcal{O}(1)$** | **$\mathcal{O}(1)$** | **$\mathcal{O}(1)$** | Insert & delete at `head` (`newNode.next = top; top = newNode;` and `top = top.next;`) — **no traversal ever needed!** |

### Bugs / Gotchas to Watch in `StackLL`
1. **Loop condition in tail-based `pop()`:** Always write `while (temp.next != top)` (NOT `temp.next == top`, which stops immediately at `head` and drops intermediate nodes when `size >= 3`!).
2. **Recursive `traverse()` (Top-to-Bottom):**
   - In a tail-based list (`head` = bottom, `top` = top), calling `printTopToBottom(node.next)` **before** printing `node.data` uses post-order recursion to print from top (`top`) down to bottom (`head`).
   - In a head-based list (`top` = `head`), a simple iterative `while (curr != null)` already prints top-to-bottom in $\mathcal{O}(1)$ extra space.

---

## 5. Complexity Summary

| Implementation | `push` | `pop` | `peek` | Space |
| :--- | :---: | :---: | :---: | :---: |
| **Array (`MyStack`)** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | $\mathcal{O}(\text{capacity})$ |
| **Linked List (Head-Top)** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | $\mathcal{O}(N)$ |
| **Linked List (Tail-Top)** | $\mathcal{O}(1)$ | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ | $\mathcal{O}(N)$ |
| **`ArrayDeque` (Modern Java)** | $\mathcal{O}(1)$ amortized | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | $\mathcal{O}(N)$ |
