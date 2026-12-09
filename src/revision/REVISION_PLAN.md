# 📋 Master DSA Revision Plan (Lectures 1–77)

**How to use each session (30–60 mins):**
1. **10–15 mins:** Skim your notes/code in the listed `src/` folder.
2. **25–40 mins:** Pick **2–3 problems** from the session and **re-code them cold** inside `src/revision/` (without peeking at old code!).
3. Mark `[x]` below once completed!

---

## ✅ Session Checklist

- [ ] **Session 1:** Complexity & Bitwise Operators
- [ ] **Session 2:** 1D Arrays — Two Pointers & Partitioning
- [ ] **Session 3:** 1D Arrays — Prefix/Suffix & Kadane's
- [ ] **Session 4:** 2D Matrices — Transforms & Search
- [ ] **Session 5:** Hashing & Classic Sorting Basics
- [ ] **Session 6:** Binary Search — Standard & Rotated
- [ ] **Session 7:** Binary Search on Answer Space
- [ ] **Session 8:** Strings & Sliding Window
- [ ] **Session 9:** Java OOPs & Collections
- [ ] **Session 10:** Recursion — Subsets & Permutations
- [ ] **Session 11:** Advanced Backtracking & 2D Grids
- [ ] **Session 12:** Divide & Conquer — Merge & Quick Sort

---

## 🗂️ Detailed Session Breakdown

| Sr. No. | Session Topic | Source Folder(s) | Core Concepts to Review | Must Re-Code Problems (No Peeking!) |
| :---: | :--- | :--- | :--- | :--- |
| **1** | **Complexity & Bitwise Operators** | `complexity`, `bitwiseOperator` | Big-O ($\mathcal{O}(1)$, $\log N$, $N$, $N \log N$, $N^2$), even/odd `(n & 1)`, shifts (`<<`, `>>`), XOR cancellation (`a ^ a = 0`), Brian Kernighan `n & (n - 1)` | `LC 136` (Single Number), `LC 191` (Number of 1 Bits), `LC 231` (Power of Two) |
| **2** | **1D Arrays: Two Pointers & Partitioning** | `arrayQuestionSolving`, `leetcode` | Opposite-end two pointers, slow/fast in-place swaps, 3-way Dutch National Flag | `LC 75` (Sort Colors), `LC 283` (Move Zeroes), `LC 11` (Container With Most Water) |
| **3** | **1D Arrays: Prefix/Suffix & Kadane's** | `arrayQuestionSolving`, `leetcode` | Running prefix/suffix accumulation (`0` vs `1` identity), Kadane's reset rule, array reversal trick | `LC 53` (Maximum Subarray), `LC 238` (Product Except Self), `LC 189` (Rotate Array) |
| **4** | **2D Matrices: Transforms & Search** | `arrayQuestionSolving`, `leetcode` | Transpose + row reverse, 4-boundary spiral simulation, top-right/bottom-left staircase walk | `LC 48` (Rotate Image), `LC 54` (Spiral Matrix), `LC 240` (Search 2D Matrix II) |
| **5** | **Hashing & Classic Sorting Basics** | `sortingAlgo`, `collections`, `leetcode` | Bubble/Selection/Insertion intuition, `HashMap` complement lookup, `HashSet` streak-leader pruning (`!set.contains(n - 1)`) | `LC 1` (Two Sum), `LC 128` (Longest Consecutive Sequence), `LC 219` (Contains Duplicate II) |
| **6** | **Binary Search: Standard & Rotated** | `binarySearch` | Overflow-safe `mid`, first/last occurrence bounds, identifying the sorted half in rotated arrays | `LC 34` (First & Last Position), `LC 33` (Search Rotated Array), `LC 153` (Min in Rotated), `LC 852` (Peak Index) |
| **7** | **Binary Search on Answer Space** | `binarySearch` | Identifying monotonic search spaces `[low .. high]` + writing greedy `isPossible(mid)` validator | `LC 875` (Koko Eating Bananas), `LC 1011` (Ship Packages), `LC 410` (Split Array Largest Sum) |
| **8** | **Strings & Sliding Window** | `strings`, `leetcode` | `StringBuilder` mutability, ASCII math (`- 'a'`, `- '0'`), fixed/variable sliding window with `freq[26]` | `LC 151` (Reverse Words), `LC 443` (String Compression), `LC 567` (Permutation in String), `LC 1456` |
| **9** | **Java OOPs & Collections** | `oops`, `collections` | 4 Pillars (Encapsulation, Inheritance, Polymorphism Overloading vs Overriding + `instanceof`, Abstraction), `ArrayList` vs `HashMap` vs `HashSet` | Review `Polymorphism.md` & `Map.getOrDefault` / `Set.add` patterns |
| **10** | **Recursion: Subsets & Permutations** | `recursion` | Base case, call stack dry run, Include/Exclude tree, sorting + duplicate skipping (`i > idx && nums[i] == nums[i-1]`) | `LC 78` (Subsets), `LC 90` (Subsets II), `LC 46` (Permutations) |
| **11** | **Advanced Backtracking & 2D Grids** | `recursion` | Choose $\to$ Explore $\to$ Unchoose state restoration, bounded pruning (`open`/`close`), directional safety (`N-Queens`, `Sudoku`) | `LC 39` (Combination Sum), `LC 22` (Generate Parentheses), `LC 51` (N-Queens), `LC 37` (Sudoku Solver) |
| **12** | **Divide & Conquer: Merge & Quick Sort** | `recursion` | Merge Sort (`temp[r - l + 1]`, `arr[start + x]`, `<=` stability), Count Inversions (`mid - i + 1`), Quick Sort (count-based `partition` + random pivot) | `LC 912` (Sort an Array), `GFG Count Inversions`, `GFG Merge/Quick Sort` |
