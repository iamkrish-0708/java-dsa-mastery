# Linked List Problem-Solving Patterns — Master Revision Notes

> **Purpose:** Quick revision reference for all core Linked List patterns, pointer tricks, and misconceptions cleared across **Lectures 78–95** (LeetCode & GFG).

---

## 1. Cycle Detection vs. Cycle Entry (Misconception Cleared)

### ❌ Common Misconception
> *"When `slow` (1x) and `fast` (2x) meet (`slow == fast`), they always meet at the first node of the cycle."*

### ✅ Reality
- `slow == fast` **only proves a cycle exists**—the meeting point can be **anywhere** inside the loop (for `[3, 2, 0, -4]` with cycle back to `2`, they meet at `-4`, not `2`).
- Finding the **first node of the cycle** is a separate step:

| Goal | Approach | Time | Space | Reference |
| :--- | :--- | :---: | :---: | :--- |
| **Detect Cycle** | Floyd's `slow` (1x) / `fast` (2x), check `slow == fast` **after** advancing | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ | `LC 141` |
| **Find Cycle Start (Optimal)** | When `slow == fast`, reset `slow = head` (keep `fast` at meeting point), move **both 1x** until `slow == fast` | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ | `LC 142` |
| **Find Cycle Start (Interview Safe)** | `Set<ListNode> seen` (store **node references**, never `.val`!); first node where `!seen.add(temp)` is the cycle start | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ | `LC 141 / 142` |
| **Cycle Length** | From any node inside loop (`slow == fast`), `do { t = t.next; size++; } while (t != slow);` | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ | `GFG Length of Loop` |

---

## 2. Slow & Fast Pointer Variations (Middle / Predecessor)

| Initialization | Loop Condition | Where `slow` Lands (Even Length `N = 4`) | Use Case |
| :--- | :--- | :--- | :--- |
| `slow = head; fast = head;` | `fast != null && fast.next != null` | **2nd middle** (node 3) | `LC 876`, `LC 234` |
| `slow = head; fast = head.next;` | `fast != null && fast.next != null` | **1st middle** (node 2) | `GFG Insert in Middle` |
| `slow = head; fast = head.next.next;` | `fast != null && fast.next != null` | **Node before 2nd middle** (node 2) | `LC 2095` (delete middle in 1 pass) |
| Track `prev = slow` before `slow = slow.next` | `fast != null && fast.next != null` | `slow` = 2nd middle, `prev` = predecessor | `LC 2095` (4 ms) |

---

## 3. K-th Node From End & Gap Pointers

- Advance `fast` by `k` steps from `head` (or `fast = front.next` if you already walked `k - 1` steps to `front`).
- **To stop at the predecessor (for deletion):**
  - Guard `if (fast == null) return head.next;` (`k == size`), then `while (fast.next != null)` → `slow.next = slow.next.next;` (`LC 19`).
- **To land directly on the k-th node from end:**
  - Loop `while (fast != null)` → `slow` lands right on the target node, even when `k == size` (`LC 1721`).

---

## 4. Dummy Node & Multi-Bucket Stitching

- **When to use `dummy = new ListNode(0, head)`:**
  - Whenever `head` itself might be deleted or replaced (`LC 82`, `LC 24`, `LC 21`, `LC 2`).
- **Duplicate Removal Distinction:**
  - **Keep 1 copy (`LC 83`):** `curr.val == curr.next.val` → skip `curr.next`, stay on `curr`.
  - **Delete ALL duplicates (`LC 82`):** `dummy` + `prev` behind `curr`; skip whole block with `prev.next = curr.next`, and **only advance `prev` in `else`** when `curr` is confirmed unique.
- **Multi-Bucket Partitioning (`GFG Sort 0s, 1s, 2s`):**
  - Give each bucket its own dummy head + tail (`zeroHead`/`zeroTail`, etc.).
  - Stitch **after** the loop (`zeroTail.next = (oneHead.next != null) ? oneHead.next : twoHead.next;`) and **cut `twoTail.next = null`** to prevent cycles!
  - *(Note: On GFG, `Node` uses `.data` and `new Node(d)` instead of LeetCode's `.val` and `ListNode(val, next)`.)*

---

## 5. In-Place Rewiring & Space Optimization ($\mathcal{O}(N) \to \mathcal{O}(1)$)

- **3-Question Checklist to optimize a brute force:**
  1. *Where am I calling `new ListNode(...)`?* Can I overwrite or reuse existing nodes (`LC 2181`, `LC 21`)?
  2. *What reference will I lose if I overwrite `.next`?* Save it (`forward`, `evenHead`, `newHead`) **before** breaking the link (`LC 206`, `LC 24`, `LC 328`).
  3. *Can `dummy` or a `fast` offset eliminate an extra pass?* (`LC 82`, `LC 2095`).
- **3-Link Pair Rewire (`LC 24`):**
  ```java
  first.next = second.next;
  second.next = first;
  prev.next = second;
  prev = first;
  ```
- **Circular-Cut Rotation (`LC 61`):**
  - Connect tail to `head`, step `size - (k % size) - 1` times to `newTail`, set `newHead = newTail.next`, cut `newTail.next = null`.

---

## 6. Reversal, Carry Propagation & Two-List Alignment

- **Iterative Reversal (`LC 206`):** `prev = null; curr = head; while (curr != null) { forward = curr.next; curr.next = prev; prev = curr; curr = forward; }`
- **Carry Propagation:**
  - Forward-stored digits (`GFG Add 1 to LL`): **`Reverse → Carry (sum % 10, sum / 10) → Reverse`**.
  - Reverse-stored digits (`LC 2`): `while (l1 != null || l2 != null || carry != 0)` with `dummy`.
- **Two-List Intersection (`LC 160`):**
  - Always compare **`a == b`** (node references, never `.val`).
  - Race `a` & `b` until one hits `null`, count `extraLen` on the longer list, advance the longer head by `extraLen`, then walk in lockstep until `a == b`.
- **Skip `m`, Delete `n` (`GFG Delete N after M`):**
  - Two bounded inner loops (`i < m && curr != null` with `prev = curr`, then `if (curr == null) break;`, then `i < n && curr != null`), followed by `prev.next = curr;`.
