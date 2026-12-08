# Lecture 76: Count Inversions — Merge Sort Application (GFG)

## 1. Problem Definition
Given an array `arr[]`, count all pairs `(i, j)` such that:
$$i < j \quad \text{and} \quad \text{arr}[i] > \text{arr}[j]$$

- **Brute Force:** Nested loop checking every pair $\implies \mathcal{O}(N^2)$ (TLE for $N \le 10^5$).
- **Optimal:** Piggyback on **Merge Sort** $\implies \mathcal{O}(N \log N)$.

---

## 2. The Core Insight: `inv += (mid - i + 1)`
During `merge(arr, start, end, mid)`:
- Left half `[start .. mid]` is **already sorted**.
- Right half `[mid + 1 .. end]` is **already sorted**.

When comparing `arr[i]` and `arr[j]`:
1. If `arr[i] <= arr[j]`: **No inversion.** Place `arr[i]` into `temp[k]` and advance `i++`.
2. If `arr[i] > arr[j]`: **Inversion!**
   - Since `[i .. mid]` is sorted ascending, every element from `i` to `mid` is $\ge \text{arr}[i] > \text{arr}[j]$.
   - Therefore, `arr[j]` forms **`(mid - i + 1)`** inversions with the left half in one $\mathcal{O}(1)$ step!
   - Place `arr[j]` into `temp[k]` and advance `j++`.

---

## 3. Common Mistakes & Lessons Learned
1. **Use `mid - i + 1`, NOT `mid - start + 1`:** Elements before `i` have already been placed and are $\le \text{arr}[j]$, so only `[i .. mid]` count!
2. **Copy-Back (`arr[start + x] = temp[x]`) is Mandatory:** Even though we only return an `int`, skipping the copy-back leaves halves unsorted at higher recursion levels, causing `mid - i + 1` to count fake inversions!
3. **Total Inversions:** `invLeft + invRight + invMerge`.

---

## 4. LeetCode Cousins
- **LC #493 (Reverse Pairs):** Exact same Merge Sort counting pattern, checking `nums[i] > 2L * nums[j]`.
- **LC #775 (Global and Local Inversions):** Compares global inversions vs adjacent local inversions.
- **LC #315 (Count of Smaller Numbers After Self):** Per-index version of Count Inversions.
