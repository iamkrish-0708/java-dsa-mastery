# Java DSA Working Notebook

[![Java CI](https://github.com/iamkrish-0708/java-dsa-mastery/actions/workflows/ci.yml/badge.svg)](https://github.com/iamkrish-0708/java-dsa-mastery/actions/workflows/ci.yml)

Personal repository containing my daily Java implementations of Data Structures, Algorithms, and Object-Oriented Programming concepts.

---

## 📝 What This Repository Is

This is my personal practice ground and learning archive. It is structured to help me:
1. Implement fundamental algorithms and data structures from scratch in Java.
2. Analyze Time & Space complexity on paper and verify the behavior through code.
3. Archive LeetCode problem solutions alongside their optimization notes and common traps.

---

## ⚙️ Requirements & Quick Start

- **JDK:** **JDK 21+** (Compiles cleanly on JDK 21 in CI; `.idea/misc.xml` pins JDK 25 locally).
- **Compile all sources:**
  ```bash
  javac -d out $(find src -name '*.java')
  ```
  *(On Windows PowerShell: `$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }; javac -d out $files`)*
- **Run a single file:**
  ```bash
  java -cp out leetcode.LC53_MaximumSubarray
  ```
- **Run automated check suite (20 core LC problems):**
  ```bash
  java -cp out testutil.RunAllChecks
  ```

---

## 📊 Repository Counts

<!-- COUNTS_START -->
| Metric | Count |
| :--- | :---: |
| **LeetCode Solutions (`src/leetcode/LC*.java`)** | 186 |
| **GeeksforGeeks Solutions (`src/gfg/*.java`)** | 15 |
| **Markdown Revision Notes (`*.md`)** | 39 |
| **Top-Level Packages (`src/*/`)** | 16 |
| **LeetCode Index** | [`src/leetcode/INDEX.md`](./src/leetcode/INDEX.md) |
| **GeeksforGeeks Index** | [`src/gfg/00_INDEX.md`](./src/gfg/00_INDEX.md) |
<!-- COUNTS_END -->

---

## 📂 Directory Structure

```text
src/
├── basics/               # Fundamental math, loops, and introductory logic
├── oops/                 # Object-Oriented Programming (Abstraction, Encapsulation, Inheritance, Polymorphism)
│   ├── abstraction/      # Abstract classes, interfaces, and contracts
│   ├── encapsulation/    # Data hiding and state validation
│   ├── inheritance/      # Class hierarchies and method overriding
│   └── polymorphism/     # Overloading and dynamic method dispatch
├── collections/          # Java Collections Framework (List, Set, Queue implementations)
│   └── notes/            # JCF Part 1–3 revision notes
├── complexity/           # Big-O asymptotic analysis notes
├── sorting/              # Standard comparison-based sorting algorithms
├── binarysearch/         # Binary Search implementations and boundary patterns
│   └── notes/            # Binary Search & BS-on-Answer pattern notes
├── bitwise/              # Bitwise manipulation and binary logic
├── strings/              # String algorithms and sliding window drills
├── recursion/            # Recursion call stack traces, backtracking, and sorting drills
│   └── notes/            # Recursion & backtracking revision notes
├── linkedlist/           # Singly & Doubly Linked List implementations from scratch
│   └── notes/            # Linked List lecture & pattern revision notes
├── stack/                # Stack implementations (Array, Linked List, ArrayDeque)
│   └── notes/            # Stack lecture & revision notes
├── revision/             # 12-Session spaced-repetition Master DSA Revision Plan & session stubs
├── arrays/               # Array-focused problem solving
├── testutil/             # Lightweight check helper (TestUtil) and 20-problem runner (RunAllChecks)
├── gfg/                  # GeeksforGeeks problem solutions (Linked List, Recursion, Sorting)
└── leetcode/             # Standalone LeetCode solutions with approach breakdowns
    ├── INDEX.md          # Auto-generated index of all LeetCode solutions
    └── notes/            # Detailed LeetCode problem notes
```

---

## 🗺️ Proposed Next Topics Roadmap

Upcoming DSA modules aligned with the lowercase package convention:
- `stackqueue/` — Monotonic Stack, Queue, Deque, Sliding Window Maximum
- `hashing/` — Custom HashMap/HashSet drills and frequency patterns
- `trees/` — Binary Trees, BSTs, Traversals, LCA, Diameter
- `heaps/` — PriorityQueue, Top-K Elements, Median Finder
- `graphs/` — BFS, DFS, Topological Sort, Shortest Paths, DSU
- `dp/` — Memoization, Tabulation, Knapsack, LIS/LCS, Grid DP

---
*Maintained by [Krish](https://github.com/iamkrish-0708).*
