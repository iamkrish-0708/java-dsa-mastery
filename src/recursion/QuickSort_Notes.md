# Lecture 77: Quick Sort — Divide & Conquer (In-Place)

## 1. Quick Revision Cheat-Sheet
- **Paradigm:** Divide & Conquer (pick a `pivot` $\to$ `partition()` puts pivot in its exact sorted home $\to$ recursively sort left and right).
- **Time Complexity:**
  - **Best / Average:** **$\mathcal{O}(N \log N)$**
  - **Worst Case:** **$\mathcal{O}(N^2)$** (already-sorted input with fixed pivot, OR all-duplicate input with 2-way partition!).
- **Space Complexity:** **$\mathcal{O}(\log N)$** average recursion stack (**In-Place**, no `temp[]` array needed).
- **Stable?** **No** (swapping across long distances breaks relative order of equal elements).

---

## 2. Count-Based Partitioning + Randomized Pivot (Krish's Lecture 77 Code)

> **Key Highlights to Remember:**
> 1. **Randomized Pivot:** Swap a random index in `[start .. end]` into `arr[start]` first so sorted arrays can't force $\mathcal{O}(N^2)$ splits.
> 2. **Find Pivot's Final Home:** Count how many elements in `[start + 1 .. end]` are `<= pivot`, then `pivotIndex = start + count`.
> 3. **Two-Pointer Fix:** Move `x` from `start` (`<= pivot`) and `y` from `end` (`> pivot`) and swap any out-of-place pair across `pivotIndex`.

```java
class QuickSortRandomized {

    static int partition(int[] arr, int start, int end) {
        // HIGHLIGHT 1: Randomized pivot avoids O(N^2) on sorted/nearly-sorted inputs
        int randIdx = start + (int) (Math.random() * (end - start + 1));
        int t = arr[start];
        arr[start] = arr[randIdx];
        arr[randIdx] = t;

        int pivot = arr[start];

        // HIGHLIGHT 2: Count elements <= pivot to find pivot's exact sorted index
        int count = 0;
        for (int i = start + 1; i <= end; i++) {
            if (arr[i] <= pivot) {
                count++;
            }
        }
        int pivotIndex = start + count;

        // Place pivot at its final sorted position
        arr[start] = arr[pivotIndex];
        arr[pivotIndex] = pivot;

        // HIGHLIGHT 3: Two-pointer sweep to push <= pivot left and > pivot right
        int x = start;
        int y = end;
        while (x < pivotIndex && y > pivotIndex) {
            while (arr[x] <= pivot) x++;
            while (arr[y] > pivot) y--;

            if (x < pivotIndex && y > pivotIndex) {
                int temp = arr[x];
                arr[x] = arr[y];
                arr[y] = temp;
                x++;
                y--;
            }
        }
        return pivotIndex;
    }

    static void quickSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int pivotIndex = partition(arr, start, end);
        quickSort(arr, start, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, end);
    }
}
```

---

## 3. Why Quick Sort Hit 1770 ms on LC 912 (vs. Merge Sort's 28 ms)
- When `nums` has **50,000 identical elements** (`[2, 2, 2, ..., 2]`):
  - Every element satisfies `arr[i] <= pivot`, so `pivotIndex` always lands at `end`!
  - Even with a randomized pivot, 2-way Quick Sort splits into `(N - 1)` and `0` $\implies \mathcal{O}(N^2)$!
  - **Fix in Practice:** Use **3-Way QuickSort (Dutch National Flag)** (`< pivot`, `== pivot`, `> pivot`) to skip equal elements, OR use **Merge Sort** which guarantees $\mathcal{O}(N \log N)$ on every input!

---

## 4. Revision FAQ: Do I Need to Remember Randomized Pivot?
- **In Interviews / Whiteboard Tracing:** Explaining fixed-pivot (`arr[start]` or `arr[end]`) is completely fine—interviewers care about your `partition()` logic. **Just mention:** *"To prevent $\mathcal{O}(N^2)$ on sorted inputs, I'd randomize the pivot."*
- **On Online Judges (LeetCode / GFG / Codeforces):** **Yes, it's important!** Almost every online judge deliberately includes already-sorted test cases (`[1, 2, 3, ..., N]`) to TLE fixed-pivot Quick Sort.
- **Easy 1-Line Rule:** Just swap a random index into `arr[start]` (`start + (int)(Math.random() * (end - start + 1))` or `start + rand.nextInt(end - start + 1)`)—the rest of your `partition()` stays 100% identical!
