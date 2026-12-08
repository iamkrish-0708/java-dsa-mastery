package recursion;

import java.util.Arrays;

// GeeksforGeeks - Count Inversions (Lecture 76)
// Difficulty: Medium
// Problem: Given an array of integers arr[], find the Inversion Count of the array.
//          Two elements arr[i] and arr[j] form an inversion if arr[i] > arr[j] and i < j.
//
// =================================================================================================
// 💡 TECHNIQUE: MERGE SORT INVERSION COUNTING (KRISH'S ACCEPTED GFG SOLVE ⚡)
// =================================================================================================
// - Mechanics & Lecture 76 Insight:
//     1. Divide & Conquer Breakdown:
//        Total inversions = (Inversions inside left half)
//                         + (Inversions inside right half)
//                         + (Split inversions across left and right halves during merge).
//     2. Why (mid - i + 1) Works During Merge:
//        When arr[i] > arr[j] (with i <= mid and j >= mid + 1):
//        Because the left half [start..mid] is already sorted in ascending order,
//        EVERY element from index i through mid is also strictly greater than arr[j]!
//        Therefore, arr[j] forms (mid - i + 1) inversions in O(1) time.
//     3. Why Copying temp Back Into arr Is Mandatory:
//        Even though inversionCount only returns an int, the (mid - i + 1) formula relies
//        strictly on both halves being sorted at every recursive level!
//
// Complexity:
//   - Time Complexity: O(N log N) — Identical to Merge Sort.
//   - Space Complexity: O(N) Auxiliary Space for temporary merge buffers + O(log N) recursion stack.
// =================================================================================================

public class CountInversions {

    static int merge(int[] arr, int start, int end, int mid) {
        int i = start;
        int j = mid + 1;
        int k = 0;
        int inv = 0;

        int[] temp = new int[end - start + 1];

        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                inv += (mid - i + 1);
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int x = 0; x < temp.length; x++) {
            arr[start + x] = temp[x];
        }

        return inv;
    }

    static int mergeSort(int[] arr, int start, int end) {
        // base case
        if (start >= end) {
            return 0;
        }
        // mid calculation
        int mid = (start + end) / 2;
        // sort left half
        int invLeft = mergeSort(arr, start, mid);
        // sort right half
        int invRight = mergeSort(arr, mid + 1, end);
        // merge call
        int invMerge = merge(arr, start, end, mid);

        // total count
        return invLeft + invRight + invMerge;
    }

    public int inversionCount(int[] arr) {
        return mergeSort(arr, 0, arr.length - 1);
    }

    public static void main(String[] args) {
        CountInversions solver = new CountInversions();

        // Test 1: [2, 4, 1, 3, 5] -> 3 ((2,1), (4,1), (4,3))
        int[] test1 = {2, 4, 1, 3, 5};
        System.out.println("Test 1: " + solver.inversionCount(test1) + " (Expected: 3) | Sorted: " + Arrays.toString(test1));

        // Test 2: [2, 3, 4, 5, 6] -> 0
        int[] test2 = {2, 3, 4, 5, 6};
        System.out.println("Test 2: " + solver.inversionCount(test2) + " (Expected: 0)");

        // Test 3: [10, 10, 10] -> 0
        int[] test3 = {10, 10, 10};
        System.out.println("Test 3: " + solver.inversionCount(test3) + " (Expected: 0)");

        // Test 4: [5, 2, 4, 1] -> 5
        int[] test4 = {5, 2, 4, 1};
        System.out.println("Test 4: " + solver.inversionCount(test4) + " (Expected: 5)");
    }
}
