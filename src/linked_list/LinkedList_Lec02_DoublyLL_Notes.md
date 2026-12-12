# Lecture 79 (Linked List Lec 02): Doubly Linked List Fundamentals

> **Code Reference:** [`DoublyLL_Basics_1.java`](./DoublyLL_Basics_1.java)

---

## 1. What Makes a Doubly Linked List (DLL) Different?
- **3-Field Node Structure:** Every `Node` stores:
  1. `data` (value)
  2. `next` (address of next node, default `null`)
  3. `previous` (address of previous node, default `null`)
- **Two-Way Navigation:** You can traverse forward from `head` (`temp.next`) **AND** backward from `tail` (`temp.previous`).
- **Biggest Complexity Upgrade over Singly LL:**
  - **`delAtTail()` drops from $\mathcal{O}(N)$ $\to$ $\mathcal{O}(1)$!** Because `tail.previous` gives instant access to the second-last node without walking from `head`.
- **Tradeoff:** Extra memory per node (one extra `previous` reference) and 4 pointer updates instead of 2 on middle insertion/deletion.

---

## 2. Complete Operations Cheat-Sheet (`DoublyLL_Basics_1.java`)

| Operation | Method | Time Complexity | Key Pointer Logic & Edge Cases |
| :--- | :--- | :---: | :--- |
| **Insert at Head** | `insertAtHead(data)` | **$\mathcal{O}(1)$** | If empty (`head == null && tail == null`), set `head = tail = newNode`. Else `newNode.next = head; head.previous = newNode; head = newNode;`. |
| **Insert at Tail** | `insertAtTail(data)` | **$\mathcal{O}(1)$** | If empty, set `head = tail = newNode`. Else `newNode.previous = tail; tail.next = newNode; tail = newNode;`. |
| **Insert at Position** | `insertAtPosition(pos, data)` | **$\mathcal{O}(N)$** | Valid range: `[1 .. size + 1]`. Delegate `1` $\to$ `insertAtHead`, `size + 1` $\to$ `insertAtTail`. Else hop `pos - 2` to `temp`, grab `forward = temp.next`, wire all 4 links! |
| **Print Forward / Back** | `printList()`, `printListBackward()` | **$\mathcal{O}(N)$** | Forward: start at `head`, step `temp.next`. Backward: start at `tail`, step `temp.previous`. |
| **Two-Pointer Search** | `search(target)` | **$\mathcal{O}(N)$** *(~N/2 steps)* | Start `front = head` (`posF = 1`) and `back = tail` (`posB = size`), meeting inward! |
| **Two-Pointer Update** | `updateValue(oldVal, newVal)` | **$\mathcal{O}(N)$** *(~N/2 steps)* | Walk `front` and `back` inward simultaneously, replacing all matches of `oldVal`. |
| **Delete at Head** | `delAtHead()` | **$\mathcal{O}(1)$** | If `head == tail` (1 node), set both `null`. Else `Node temp = head.next; temp.previous = null; head = temp;`. |
| **Delete at Tail** | `delAtTail()` | **$\mathcal{O}(1)$** | **Huge upgrade!** If `head == tail`, set both `null`. Else `Node temp = tail.previous; temp.next = null; tail = temp;`. |
| **Delete at Position** | `delAtPosition(pos)` | **$\mathcal{O}(N)$** | Hop `pos - 1` directly onto `curr`. Grab `back = curr.previous` and `front = curr.next`, isolate `curr`, and link `back.next = front; front.previous = back;`. |

---

## 3. Critical Pointer Mechanics & Edge Cases to Revise

### A. The 4-Link Middle Insertion (`temp` $\leftrightarrow$ `newNode` $\leftrightarrow$ `forward`)
When inserting between `temp` and `forward = temp.next`:
```java
newNode.next = forward;
newNode.previous = temp;
temp.next = newNode;
forward.previous = newNode;
```
Saving `forward = temp.next` first guarantees you never lose the right side of the list!

### B. The Middle Deletion (`back` $\leftrightarrow$ `curr` $\leftrightarrow$ `front`)
Unlike Singly LL (`pos - 2`), in Doubly LL you can land directly on `curr` (`pos - 1` hops) and grab both neighbors:
```java
Node back = curr.previous;
Node front = curr.next;

curr.previous = null; // Cleanly detach curr for Garbage Collector
curr.next = null;

back.next = front;
front.previous = back;
```

### C. Single-Node Deletion (`head == tail`)
When deleting the only node in a 1-element list, `head.next` / `tail.previous` is `null`—so doing `temp.previous = null` would throw `NullPointerException`! Always guard with `if (head == tail) { head = null; tail = null; }` first.

### D. Two Subtle Edge Cases Spotted in Code-Along Review
1. **Middle Node in Odd-Length Two-Pointer Search/Update:**
   `while (front != back && front.previous != back)` exits right *before* checking the middle node when `front == back` (odd length). Adding an extra check `if (front == back)` after the loop (or checking `front.data` when `front == back`) ensures the exact middle element is never skipped!
2. **Double `size--` in `delAtPosition()`:**
   Remember to add `return;` after calling `delAtHead()` (`pos == 1`) and `delAtTail()` (`pos == size`), since those methods already decrement `size`!
