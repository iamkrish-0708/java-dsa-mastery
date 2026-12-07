# Lecture 75: Merge Sort — Divide & Conquer (`LC 912`)

## 1. Core Paradigm: Divide & Conquer
Merge Sort splits an array recursively until every piece has size $\le 1$ (trivially sorted), then merges sorted halves back together in linear time.

1. **Divide:** Split `[start .. end]` at `mid = start + (end - start) / 2`.
2. **Conquer:** Recursively sort `[start .. mid]` and `[mid + 1 .. end]`.
3. **Combine (`merge`):** Merge the two sorted halves into one sorted window `[start .. end]`.

---

## 2. Critical Implementation Details

### A. Why `temp` Must Be Sized `end - start + 1` (Not `nums.length`)
Each `merge()` call only owns the current window `[start .. end]`, not the entire `nums` array.
- If `temp` were `new int[nums.length]`, merging a 2-element slice leaves the remaining slots filled with `0`s.
- Sizing `new int[end - start + 1]` allocates strictly the exact slice length.

### B. Why Copy Back Uses `nums[start + x] = temp[x]` (Not `nums[x]`)
`temp[0]` holds the smallest element of the **current slice** `[start .. end]`.
- For the right half (`start = 2, end = 3`), `temp` belongs at `nums[2]` and `nums[3]`.
- Writing to `nums[x]` (`x = 0`) would overwrite the already-sorted left half!
- Using `nums[start + x] = temp[x]` pastes `temp` directly back into its rightful window.

### C. Single `temp[]` vs. Two Separate Arrays (`left[]`, `right[]`)
- **Two-array style:** Copies `[start..mid]` into `left[]` and `[mid+1..end]` into `right[]`, then writes directly into `nums`.
- **Single `temp[]` style (Krish's LC 912):** Reads directly from `nums` into one `temp[]` and copies back. Same $\mathcal{O}(N \log N)$ time and $\mathcal{O}(N)$ space, with **half the array allocations per merge**!

### D. Stability (`nums[i] <= nums[j]`)
Using `<=` instead of `<` ensures that when two elements are equal, the element from the **left half** is picked first—preserving relative order (**Stable Sort**).

---

## 3. Complexity Analysis
- **Recurrence:** $T(N) = 2T(N/2) + \mathcal{O}(N)$
- **Time Complexity:** **$\mathcal{O}(N \log N)$** in Best, Average, **and Worst** cases (unlike Quicksort's $\mathcal{O}(N^2)$ worst case).
- **Space Complexity:** **$\mathcal{O}(N)$** auxiliary space for `temp[]` + $\mathcal{O}(\log N)$ recursion stack.
