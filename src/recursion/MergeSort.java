package recursion;

import java.util.Arrays;

// GeeksforGeeks - Merge Sort
// Difficulty: Medium
// Problem: Given an array arr[], its starting position l and its ending position r.
//          Sort the array using the merge sort algorithm.
//
// =================================================================================================
// 💡 TECHNIQUE: DIVIDE & CONQUER — MERGE SORT FROM SCRATCH (KRISH'S ZERO-REVISION SOLVE ⚡)
// =================================================================================================
// - Mechanics:
//     1. Coded completely from scratch without referring to notes!
//     2. Divide at mid = (l + r) / 2, recursively sort [l..mid] and [mid + 1..r].
//     3. Merge into single temporary buffer temp of exact size (r - l + 1), preserving
//        stability via <=, then write back to arr[x + l] = temp[x].
//
// Complexity:
//   - Time Complexity: O(N log N) — Guaranteed across all cases.
//   - Space Complexity: O(N) Auxiliary Space + O(log N) recursion stack.
// =================================================================================================

public class MergeSort {

    static void merge(int arr[], int l, int r, int mid) {
        int i = l;
        int j = mid + 1;
        int k = 0;
        int[] temp = new int[r - l + 1];
        while (i <= mid && j <= r) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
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
        while (j <= r) {
            temp[k] = arr[j];
            j++;
            k++;
        }
        for (int x = 0; x < temp.length; x++) {
            arr[x + l] = temp[x];
        }
    }

    public void mergeSort(int arr[], int l, int r) {
        // base case
        if (l >= r) {
            return;
        }

        int mid = (l + r) / 2;

        mergeSort(arr, l, mid);
        mergeSort(arr, mid + 1, r);

        merge(arr, l, r, mid);
    }

    public static void main(String[] args) {
        MergeSort solver = new MergeSort();
        int[] arr1 = {4, 1, 3, 9, 7};
        solver.mergeSort(arr1, 0, arr1.length - 1);
        System.out.println("Test 1: " + Arrays.toString(arr1) + " (Expected: [1, 3, 4, 7, 9])");

        int[] arr2 = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        solver.mergeSort(arr2, 0, arr2.length - 1);
        System.out.println("Test 2: " + Arrays.toString(arr2) + " (Expected: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10])");
    }
}
