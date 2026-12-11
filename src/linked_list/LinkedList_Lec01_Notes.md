# Lecture 78 (Linked List Lec 01): Singly Linked List Fundamentals

> **Code Reference:** [`LinkedListBasics_1.java`](./LinkedListBasics_1.java)

---

## 1. What & Why Linked List?
- **Linear Data Structure:** Elements are arranged sequentially via node links rather than contiguous RAM slots.
- **Dynamic Size:** Grows and shrinks dynamically at runtime (no fixed capacity or costly array resizing).
- **Non-Contiguous Memory:** Nodes can live anywhere in heap memory; each `Node` stores:
  1. `data` (the value)
  2. `next` (reference/address of the next `Node`, defaulting to `null`)
- **Key Pointers:**
  - `head`: Starting node of the Linked List (`null` when empty).
  - `tail`: Ending node of the Linked List (`tail.next == null`).
  - `size`: Tracks total node count in $\mathcal{O}(1)$.
- **Array vs. Linked List Tradeoff:**
  - **Random Access / Search:** Array is $\mathcal{O}(1)$ via index; Linked List is **$\mathcal{O}(N)$** (must traverse from `head` to `tail`).
  - **Insert / Delete at Head:** Array is $\mathcal{O}(N)$ (shifting); Linked List is **$\mathcal{O}(1)$**.
- **Real-World Applications:** OS process scheduling/memory management, browser forward/backward & undo/redo stacks, music playlists, and Graph Adjacency Lists.

---

## 2. Types of Linked Lists
1. **Singly Linked List (SLL):** Each node stores `data` + `next` (one-way traversal).
2. **Doubly Linked List (DLL):** Each node stores `prev` + `data` + `next` (two-way traversal, $\mathcal{O}(1)$ tail deletion).
3. **Circular Linked List (CLL):** Last node points back to `head` instead of `null` (exists as both **Singly Circular** and **Doubly Circular**).

---

## 3. Complete Operations Cheat-Sheet (`LinkedListBasics_1.java`)

| Operation | Method | Time Complexity | Key Logic & Edge Cases |
| :--- | :--- | :---: | :--- |
| **Insert at Head** | `insertAtHead(data)` | **$\mathcal{O}(1)$** | If empty (`head == null && tail == null`), set both `head = tail = newNode`. Else `newNode.next = head; head = newNode;`. |
| **Insert at Tail** | `insertAtTail(data)` | **$\mathcal{O}(1)$** *(with `tail`)* | If empty, set `head = tail = newNode`. Else `tail.next = newNode; tail = newNode;`. |
| **Insert at Position** | `insertAtPosition(pos, data)` | **$\mathcal{O}(N)$** | Valid range: `[1 .. size + 1]`. Delegate `pos == 1` to `insertAtHead`, `pos == size + 1` to `insertAtTail`. Otherwise hop **`pos - 2`** times to reach `prevNode`. |
| **Print / Traverse** | `printList()` | **$\mathcal{O}(N)$** | Start `temp = head`, loop `while (temp != null)`, advance `temp = temp.next`. |
| **Getters / Clear** | `isEmpty`, `getSize`, `getHead`, `getTail`, `clear` | **$\mathcal{O}(1)$** | `getHead`/`getTail` guard `== null` $\to$ `-1`. `clear()` resets `head = null; tail = null; size = 0;`. |
| **Search** | `search(target)` | **$\mathcal{O}(N)$** | Traverse with `position = 1`, return `[1, position]` on match, `[0, 0]` if absent. |
| **Update at Pos** | `updateAtPosition(pos, data)` | **$\mathcal{O}(N)$** | Valid range: `[1 .. size]`. Hop **`pos - 1`** times to land directly on the target node and overwrite `temp.data`. |
| **Update by Value** | `updateByValue(old, new)` | **$\mathcal{O}(N)$** | Full traversal updating **all** nodes matching `oldVal`, using a `boolean flag` to report if found. |
| **Delete at Head** | `delAtHead()` | **$\mathcal{O}(1)$** | Guard empty. If `size == 1`, call `clear()`. Else `head = head.next; size--;`. |
| **Delete at Tail** | `delAtTail()` | **$\mathcal{O}(N)$** | Guard empty. If `size == 1`, call `clear()`. Else hop **`size - 2`** times to reach second-last node `temp`, set `temp.next = null; tail = temp; size--;`. |
| **Delete at Pos** | `delAtPosition(pos)` | **$\mathcal{O}(N)$** | Valid range: `[1 .. size]`. Delegate `1` $\to$ `delAtHead`, `size` $\to$ `delAtTail`. Else hop `pos - 2` to `prev`, link `prev.next = curr.next`, set `curr = null`. |
| **Delete by Value** | `delByValue(val)` | **$\mathcal{O}(N)$** | Traverse to find first matching node's 1-based `pos`, then delegate to `delAtHead`, `delAtTail`, or `delAtPosition(pos)`. |

---

## 4. Critical Pointer Traps to Remember During Revision
1. **Never Break the Chain on Middle Insert:**
   Always link the new node **first** before overwriting `prevNode.next`:
   ```java
   newNode.next = prevNode.next; // 1. Save rest of the list first!
   prevNode.next = newNode;      // 2. Now attach newNode
   ```
   *(Reversing these two lines causes `newNode.next = newNode` — infinite self-loop and lost tail!)*
2. **`pos - 1` vs. `pos - 2` (1-Based Indexing):**
   - To land **on** node `pos` (e.g. `updateAtPosition`): hop **`pos - 1`** times.
   - To land **one node before** `pos` (e.g. `insertAtPosition`, `delAtPosition`): hop **`pos - 2`** times.
3. **Single-Node Deletion (`size == 1`):**
   Always reset **both** `head = null` AND `tail = null` (via `clear()`), otherwise `tail` stays dangling onto the deleted node!
4. **Why `delAtTail()` is $\mathcal{O}(N)$ in Singly LL:**
   Even though we have a `tail` pointer, Singly LL has **no `prev` pointer**—so you must walk `size - 2` steps from `head` to find the second-last node!
