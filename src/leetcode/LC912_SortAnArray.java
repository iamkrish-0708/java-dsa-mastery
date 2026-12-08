package leetcode;

import java.util.Arrays;

// LeetCode #912 - Sort an Array
// Difficulty: Medium
// Problem: Given an array of integers nums, sort the array in ascending order and return it.
//          You must solve the problem without using any built-in functions in O(n log(n)) time complexity
//          and with the smallest space complexity possible.
//
// =================================================================================================
// 💡 TECHNIQUE: DIVIDE & CONQUER — MERGE SORT (KRISH'S SOLVE - 28 ms ⚡)
// =================================================================================================
// - Mechanics & Lecture 75 Breakdown:
//     1. Divide (mergeSort):
//        - Base case: if (start >= end) return; (subarray of size 0 or 1 is already sorted).
//        - Split at mid = (start + end) / 2 (or start + (end - start) / 2).
//        - Recursively sort left half [start..mid] and right half [mid + 1..end].
//     2. Conquer / Merge (merge):
//        - Allocate single temporary buffer temp of exact slice size (end - start + 1).
//        - Maintain i = start (left), j = mid + 1 (right), k = 0 (temp).
//        - Compare nums[i] <= nums[j] (<= preserves stability!) and fill temp[k++].
//        - Flush any leftover elements from left or right half.
//        - Copy temp back into the exact window [start..end] via nums[start + x] = temp[x].
//
// Complexity:
//   - Time Complexity: O(N log N) — Guaranteed across best, average, and worst cases (T(N) = 2T(N/2) + O(N)).
//   - Space Complexity: O(N) Auxiliary Space for temporary merge buffers + O(log N) recursion stack.
// =================================================================================================

public class LC912_SortAnArray {

    static void merge(int[] nums, int start, int end, int mid) {
        int i = start; // start pointer of left half
        int j = mid + 1; // start pointer of right half
        int k = 0; // start pointer of sorted array building
        int[] temp = new int[end - start + 1];

        // runs until one of the halves is out of elements or exhausted
        while (i <= mid && j <= end) {
            if (nums[i] <= nums[j]) {
                temp[k] = nums[i];
                i++;
            } else {
                temp[k] = nums[j];
                j++;
            }
            k++;
        }

        // writes remaining element in left half
        while (i <= mid) {
            temp[k] = nums[i];
            i++;
            k++;
        }

        // writes remaining element in right half
        while (j <= end) {
            temp[k] = nums[j];
            j++;
            k++;
        }

        // copy temp into nums to arrange it in sorted order
        for (int x = 0; x < temp.length; x++) {
            nums[start + x] = temp[x];
        }
    }

    static void mergeSort(int[] nums, int start, int end) {
        // base case
        if (start >= end) {
            return;
        }
        // mid calculation
        int mid = (start + end) / 2;
        // sort left half
        mergeSort(nums, start, mid);
        // sort right half
        mergeSort(nums, mid + 1, end);
        // merge two sorted halves
        merge(nums, start, end, mid);
    }

    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    // Approach 2: Randomized Quick Sort (Lecture 77 — 1770 ms due to all-duplicate O(N^2) test cases)
    static int partition(int[] arr, int start, int end) {
        int randIdx = start + (int) (Math.random() * (end - start + 1));
        int t = arr[start];
        arr[start] = arr[randIdx];
        arr[randIdx] = t;

        int pivot = arr[start];
        int count = 0;
        for (int i = start + 1; i <= end; i++) {
            if (arr[i] <= pivot) {
                count++;
            }
        }
        int pivotIndex = count + start;

        arr[start] = arr[pivotIndex];
        arr[pivotIndex] = pivot;

        int x = start;
        int y = end;
        while (x < pivotIndex && y > pivotIndex) {
            while (arr[x] <= pivot) {
                x++;
            }
            while (arr[y] > pivot) {
                y--;
            }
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

    public int[] sortArrayQuick(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    public static void main(String[] args) {
        LC912_SortAnArray solver = new LC912_SortAnArray();

        // Test 1: [5, 2, 3, 1] -> [1, 2, 3, 5]
        int[] test1 = {5, 2, 3, 1};
        System.out.println("Test 1: " + Arrays.toString(solver.sortArray(test1)) + " (Expected: [1, 2, 3, 5])");

        // Test 2: [5, 1, 1, 2, 0, 0] -> [0, 0, 1, 1, 2, 5]
        int[] test2 = {5, 1, 1, 2, 0, 0};
        System.out.println("Test 2: " + Arrays.toString(solver.sortArray(test2)) + " (Expected: [0, 0, 1, 1, 2, 5])");

        // Test 3: [5, 2, 8, 1] -> [1, 2, 5, 8]
        int[] test3 = {5, 2, 8, 1};
        System.out.println("Test 3: " + Arrays.toString(solver.sortArray(test3)) + " (Expected: [1, 2, 5, 8])");
    }
}
