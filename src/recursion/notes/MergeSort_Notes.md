# Lecture 75: Merge Sort — Divide & Conquer (`LC 912`)

## 1. Quick Revision Cheat-Sheet
- **Paradigm:** Divide & Conquer (split $\to$ sort halves $\to$ merge sorted halves).
- **Time Complexity:** **$\mathcal{O}(N \log N)$** in Best, Average, and Worst cases ($T(N) = 2T(N/2) + \mathcal{O}(N)$).
- **Space Complexity:** **$\mathcal{O}(N)$** auxiliary space (**Not in-place**) + $\mathcal{O}(\log N)$ recursion stack.
- **Stable?** **Yes**, as long as you use `<=` (left element wins ties).
- **Mid Formula:** `int mid = start + (end - start) / 2;` (avoids integer overflow).

---

## 2. Approach 1: Krish's Single-`temp[]` Way (1 Allocation Per Merge)

> **Key Highlights to Remember:**
> 1. `temp` is sized **`end - start + 1`** (only the current slice, NOT `nums.length`).
> 2. Write back using **`nums[start + x] = temp[x]`** (never `nums[x]`, otherwise right-half merges overwrite index `0`!).
> 3. **1 heap allocation** per `merge()` call instead of 2.

```java
class MergeSortSingleTemp {

    static void merge(int[] nums, int start, int end, int mid) {
        int i = start;      // Pointer for sorted left half  [start .. mid]
        int j = mid + 1;    // Pointer for sorted right half [mid + 1 .. end]
        int k = 0;          // Pointer for temp[]

        // HIGHLIGHT 1: Size temp strictly to the current window [start .. end]
        int[] temp = new int[end - start + 1];

        // Merge both halves while elements remain in both
        while (i <= mid && j <= end) {
            // HIGHLIGHT 2: Use <= (not <) to preserve stability on equal elements
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        // Flush any remaining elements from left or right half
        while (i <= mid) temp[k++] = nums[i++];
        while (j <= end) temp[k++] = nums[j++];

        // HIGHLIGHT 3: Copy back starting at `start`, NOT 0!
        // Right-half slices belong at nums[start .. end], leaving earlier indices intact.
        for (int x = 0; x < temp.length; x++) {
            nums[start + x] = temp[x];
        }
    }

    static void mergeSort(int[] nums, int start, int end) {
        // Base case: 0 or 1 element is already sorted
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        mergeSort(nums, start, mid);       // Sort left half
        mergeSort(nums, mid + 1, end);     // Sort right half
        merge(nums, start, end, mid);      // Merge two sorted halves
    }

    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }
}
```

---

## 3. Approach 2: Lecture Two-Array Way (`left[]` + `right[]`, `k = s`)

> **Key Highlights to Remember:**
> 1. Split lengths: `len1 = mid - s + 1` and `len2 = e - mid`.
> 2. Copy elements **out** into `left[]` and `right[]` first.
> 3. Merge **directly back into `arr[]` starting at `k = s`**, so **no final copy-back loop is needed**!

```java
class MergeSortTwoArrays {

    static void merge(int[] arr, int s, int e, int mid) {
        // HIGHLIGHT 1: Exact lengths of the two halves
        int len1 = mid - s + 1;
        int len2 = e - mid;

        int[] left = new int[len1];
        int[] right = new int[len2];

        // HIGHLIGHT 2: Copy both halves out into separate arrays
        int mainIndex = s;
        for (int i = 0; i < len1; i++) {
            left[i] = arr[mainIndex++];
        }

        mainIndex = mid + 1;
        for (int j = 0; j < len2; j++) {
            right[j] = arr[mainIndex++];
        }

        // HIGHLIGHT 3: Start k = s to write straight back into arr[s .. e]
        // (No extra copy-back loop needed at the end!)
        int i = 0, j = 0, k = s;

        while (i < len1 && j < len2) {
            if (left[i] <= right[j]) { // <= preserves stability
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        // Flush remaining elements
        while (i < len1) arr[k++] = left[i++];
        while (j < len2) arr[k++] = right[j++];
    }

    static void mergeSort(int[] arr, int s, int e) {
        if (s >= e) {
            return;
        }

        int mid = s + (e - s) / 2;

        mergeSort(arr, s, mid);
        mergeSort(arr, mid + 1, e);
        merge(arr, s, e, mid);
    }
}
```

---

## 4. Quick Comparison (Which to Use?)
| Feature | Single `temp[]` (Krish) | Two Arrays `left[]` + `right[]` (Lecture) |
| :--- | :--- | :--- |
| **Time / Space** | $\mathcal{O}(N \log N)$ / $\mathcal{O}(N)$ | $\mathcal{O}(N \log N)$ / $\mathcal{O}(N)$ |
| **Heap Allocations** | **1** array per merge (lighter GC) | 2 arrays per merge |
| **Write-Back** | Needs `nums[start + x] = temp[x]` | Direct via `k = s` (no copy-back loop) |
| **Inversion Count (`Lec 76`)** | `inv += (mid - i + 1)` | `inv += (len1 - i)` |
| **Pro Optimization** | Allocate `temp` **once** before `mergeSort` and skip `merge` if `nums[mid] <= nums[mid + 1]` | — |
