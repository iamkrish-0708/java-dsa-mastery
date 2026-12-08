package leetcode;

// LeetCode #775 - Global and Local Inversions
// Difficulty: Medium
// Problem: You are given an integer array nums of length n which represents a permutation of all the integers
//          in the range [0, n - 1].
//          - A global inversion is a pair (i, j) where 0 <= i < j < n and nums[i] > nums[j].
//          - A local inversion is an index i where 0 <= i < n - 1 and nums[i] > nums[i + 1].
//          Return true if the number of global inversions is equal to the number of local inversions.
//
// =================================================================================================
// 💡 TECHNIQUE: MERGE SORT INVERSION COUNTING ➔ OPTIMIZED MERGE SORT ➔ O(N) INVARIANT (58 ms ➔ 40 ms ➔ 1 ms ⚡)
// =================================================================================================
// - Mechanics & Insights:
//     1. Approach 1 (Merge Sort Global Inversions — Krish's Initial Solve, 58 ms):
//        Count adjacent local inversions in O(N), then count all global inversions in O(N log N)
//        using Lecture 76's Merge Sort inversion counter, and check (globalInv == localInv).
//     2. Approach 2 (Optimized Merge Sort — Krish's Tuned Solve, 40 ms):
//        Pre-allocate temp[] ONCE outside recursion (zero heap allocations per merge) and skip
//        merge() whenever nums[mid] <= nums[mid + 1] (0 split inversions when already sorted).
//     3. Approach 3 (O(N) Permutation Displacement Invariant — 1 ms Beats 100%):
//        Every local inversion is ALREADY a global inversion. Thus, global == local if and only if
//        there is NO non-local inversion (no pair i, j with j >= i + 2 and nums[i] > nums[j]).
//        Because nums is a permutation of [0 .. n - 1], any element displaced by more than 1 from
//        its sorted index (Math.abs(nums[i] - i) > 1) guarantees a non-local inversion -> return false!
//
// Complexity:
//   - Approach 1 (Merge Sort): O(N log N) Time, O(N) Auxiliary Space.
//   - Approach 2 (Permutation Invariant): O(N) Time, O(1) Auxiliary Space.
// =================================================================================================

public class LC775_GlobalAndLocalInversions {

    static int merge(int[] nums, int s, int e, int mid) {
        int i = s;
        int j = mid + 1;
        int k = 0;
        int inv = 0;
        int[] temp = new int[e - s + 1];
        while (i <= mid && j <= e) {
            if (nums[i] <= nums[j]) {
                temp[k] = nums[i];
                i++;
            } else {
                inv += (mid - i + 1);
                temp[k] = nums[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = nums[i];
            i++;
            k++;
        }
        while (j <= e) {
            temp[k] = nums[j];
            j++;
            k++;
        }
        for (int x = 0; x < temp.length; x++) {
            nums[s + x] = temp[x];
        }
        return inv;
    }

    static int mergeSort(int[] nums, int s, int e) {
        if (s >= e) {
            return 0;
        }
        int mid = (s + e) / 2;
        int leftInv = mergeSort(nums, s, mid);
        int rightInv = mergeSort(nums, mid + 1, e);
        int mergeInv = merge(nums, s, e, mid);
        return (leftInv + rightInv + mergeInv);
    }

    // Approach 1: Merge Sort Global vs Local Inversions (Krish's Accepted Solve - 58 ms)
    public boolean isIdealPermutation(int[] nums) {
        int localInv = 0;
        int i = 0;
        while ((i + 1) < nums.length) {
            if (nums[i] > nums[i + 1]) {
                localInv++;
            }
            i++;
        }
        int globalInv = mergeSort(nums, 0, nums.length - 1);
        return (globalInv == localInv);
    }

    // Approach 2: Optimized Merge Sort (Single temp[] + Sorted-Slice Skip — 40 ms)
    static int mergeOpt(int[] nums, int[] temp, int s, int e, int mid) {
        int i = s;
        int j = mid + 1;
        int k = s;
        int inv = 0;
        while (i <= mid && j <= e) {
            if (nums[i] <= nums[j]) {
                temp[k] = nums[i];
                i++;
            } else {
                inv += (mid - i + 1);
                temp[k] = nums[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = nums[i];
            i++;
            k++;
        }
        while (j <= e) {
            temp[k] = nums[j];
            j++;
            k++;
        }
        for (int x = s; x <= e; x++) {
            nums[x] = temp[x];
        }
        return inv;
    }

    static int mergeSortOpt(int[] nums, int[] temp, int s, int e) {
        if (s >= e) {
            return 0;
        }
        int mid = s + (e - s) / 2;
        int leftInv = mergeSortOpt(nums, temp, s, mid);
        int rightInv = mergeSortOpt(nums, temp, mid + 1, e);
        if (nums[mid] <= nums[mid + 1]) {
            return leftInv + rightInv;
        }
        int mergeInv = mergeOpt(nums, temp, s, e, mid);
        return (leftInv + rightInv + mergeInv);
    }

    public boolean isIdealPermutationFastMerge(int[] nums) {
        int localInv = 0;
        int i = 0;
        while ((i + 1) < nums.length) {
            if (nums[i] > nums[i + 1]) {
                localInv++;
            }
            i++;
        }
        int[] temp = new int[nums.length];
        int globalInv = mergeSortOpt(nums, temp, 0, nums.length - 1);
        return (globalInv == localInv);
    }

    // Approach 3: O(N) Permutation Displacement Invariant (1 ms Beats 100%)
    public boolean isIdealPermutationOptimal(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (Math.abs(nums[i] - i) > 1) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        LC775_GlobalAndLocalInversions solver = new LC775_GlobalAndLocalInversions();

        // Test 1: [1, 0, 2] -> true (1 global, 1 local)
        System.out.println("Test 1 MergeSort: " + solver.isIdealPermutation(new int[]{1, 0, 2}) + " (Expected: true)");
        System.out.println("Test 1 Optimal:   " + solver.isIdealPermutationOptimal(new int[]{1, 0, 2}) + " (Expected: true)");

        // Test 2: [1, 2, 0] -> false (2 global, 1 local)
        System.out.println("Test 2 MergeSort: " + solver.isIdealPermutation(new int[]{1, 2, 0}) + " (Expected: false)");
        System.out.println("Test 2 Optimal:   " + solver.isIdealPermutationOptimal(new int[]{1, 2, 0}) + " (Expected: false)");
    }
}
