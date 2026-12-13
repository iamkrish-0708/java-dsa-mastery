# Lecture 80 (Linked List Lec 03): Circular Singly & Circular Doubly Linked Lists

> **Code References:** [`Circular_SinglyLL.java`](./Circular_SinglyLL.java) | [`Circular_DoublyLL.java`](./Circular_DoublyLL.java)

---

## 1. What Makes a Circular Linked List (CLL) Different?
- **No `null` Termination:** Unlike regular Singly/Doubly LLs, the list forms a closed loop:
  - **Circular Singly LL (CSLL):** `tail.next = head` (every node has a non-null `next`).
  - **Circular Doubly LL (CDLL):** `tail.next = head` **AND** `head.prev = tail` (bidirectional closed loop).
- **Traversal Uses `do-while` Instead of `while (curr != head)`:**
  - Starting at `curr = head`, a `while (curr != head)` loop would exit immediately on step 0!
  - Using **`do { ... curr = curr.next; } while (curr != head);`** guarantees `head` is processed once and stops cleanly when wrapping back to `head`.
- **Single-Node Invariant (`head == tail`):**
  - When inserting into an empty list (`size == 1`), the single node points to **itself**:
    `tail.next = head` (and `head.prev = tail` in CDLL).
  - When deleting the last remaining node (`head == tail`), clear circular links before setting `head = null; tail = null;`.

---

## 2. Operations Cheat-Sheet: Circular Singly LL (`Circular_SinglyLL.java`)

| Operation | Method | Time Complexity | Key Circular Invariant |
| :--- | :--- | :---: | :--- |
| **Insert at Head** | `insertAtHead(data)` | **$\mathcal{O}(1)$** | Empty: `head = tail = newNode; tail.next = head;`. Else: `newNode.next = head; head = newNode; tail.next = head;`. |
| **Insert at Tail** | `insertAtTail(data)` | **$\mathcal{O}(1)$** | Empty: same. Else: `tail.next = newNode; tail = newNode; tail.next = head;`. |
| **Insert at Position** | `insertAtPosition(pos, data)` | **$\mathcal{O}(N)$** | Delegate `1` $\to$ `insertAtHead`, `size + 1` $\to$ `insertAtTail`. Else hop `pos - 2` to `prevNode` and link `prevNode -> currNode -> nextNode`. |
| **Print / Search** | `printList()`, `search(target)` | **$\mathcal{O}(N)$** | Guard `isEmpty()`, then run `do { ... } while (curr != head);`. |
| **Delete at Head** | `delAtHead()` | **$\mathcal{O}(1)$** | Single node: `head.next = null; head = tail = null;`. Else: `head = head.next; temp.next = null; tail.next = head;`. |
| **Delete at Tail** | `delAtTail()` | **$\mathcal{O}(N)$** | Must traverse from `head` until `temp.next == tail` (no `prev` pointer in CSLL!), then `tail = temp; tail.next = head;`. |
| **Delete at Position** | `delAtPosition(pos)` | **$\mathcal{O}(N)$** | Delegate `1` / `size`. Else hop `pos - 2` to `prevNode`, bypass `curr`, and detach `curr.next = null`. |

---

## 3. Operations Cheat-Sheet: Circular Doubly LL (`Circular_DoublyLL.java`)

| Operation | Method | Time Complexity | Key Circular Invariant |
| :--- | :--- | :---: | :--- |
| **Insert at Head** | `insertAtHead(data)` | **$\mathcal{O}(1)$** | Empty: `tail.next = head; head.prev = tail;`. Else wire `newNode.next = head; head.prev = newNode; head = newNode; head.prev = tail; tail.next = head;`. |
| **Insert at Tail** | `insertAtTail(data)` | **$\mathcal{O}(1)$** | Wire `tail.next = newNode; newNode.prev = tail; tail = newNode; tail.next = head; head.prev = tail;`. |
| **Insert at Position** | `insertAtPosition(pos, data)` | **$\mathcal{O}(N)$** | Hop `pos - 2` to `prevNode`, grab `nextNode = prevNode.next`, wire all 4 bidirectional links. |
| **Two-Pointer Search** | `search(target)` | **$\mathcal{O}(N)$** *(~N/2 steps)* | `front = head`, `back = tail`, `do-while (front != back && front.prev != back)`, plus post-loop check for `front == back` (odd middle) and `front.next == back`. |
| **Delete at Head** | `delAtHead()` | **$\mathcal{O}(1)$** | Move `head = head.next`, detach old `head.prev = null`, re-link `head.prev = tail; tail.next = head;`. |
| **Delete at Tail** | `delAtTail()` | **$\mathcal{O}(1)$** | **Upgrade from CSLL!** Use `tail.prev` directly (`newTail = tail.prev`), re-link `tail.next = head; head.prev = tail;`. |
| **Delete at Position** | `delAtPosition(pos)` | **$\mathcal{O}(N)$** | Hop `pos - 2` to `prevNode`, grab `delNode = prevNode.next`, `nextNode = delNode.next`, null `delNode` links, wire `prevNode <-> nextNode`. |

---

## 4. Quick Comparison: All 4 Linked List Variants

| Feature | Singly LL | Doubly LL | Circular Singly LL | Circular Doubly LL |
| :--- | :---: | :---: | :---: | :---: |
| **`delAtTail()`** | $\mathcal{O}(N)$ | **$\mathcal{O}(1)$** | $\mathcal{O}(N)$ | **$\mathcal{O}(1)$** |
| **Backward Traversal** | No | Yes | No | Yes |
| **Tail Points To** | `null` | `null` | `head` | `head` (and `head.prev = tail`) |
| **Print Loop** | `while (curr != null)` | `while (curr != null)` | `do-while (curr != head)` | `do-while (curr != head)` |
