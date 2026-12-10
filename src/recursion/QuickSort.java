package recursion;

import java.util.Arrays;

// GeeksforGeeks - Quick Sort
// Difficulty: Medium
// Problem: Quick Sort is a Divide and Conquer algorithm. It picks an element as a pivot and partitions
//          the given array around the picked pivot.
//          Given an array arr[], its starting position low and its ending position high,
//          implement the partition() and quickSort() functions to sort the array.
//
// =================================================================================================
// 💡 TECHNIQUE: COUNT-BASED RANDOMIZED QUICK SORT (KRISH'S ACCEPTED GFG SOLVE ⚡)
// =================================================================================================
// - Mechanics:
//     1. Base Case: if (low >= high) return; (0 or 1 element is already sorted).
//     2. Randomized Pivot Selection: Swap a random index in [low..high] into arr[low].
//        (Note: use (high - low + 1) to cover the full inclusive range [low..high].)
//     3. Count-Based Pivot Placement:
//        Count elements in [low + 1 .. high] that are <= pivot, then pivotIndex = low + count.
//        Swap pivot into arr[pivotIndex].
//     4. Two-Pointer Partitioning:
//        Push elements <= pivot to the left of pivotIndex and > pivot to the right.
//     5. Recurse on [low .. pivotIndex - 1] and [pivotIndex + 1 .. high].
//
// Complexity:
//   - Time Complexity: O(N log N) Average, O(N^2) Worst Case.
//   - Space Complexity: O(log N) Average Recursion Stack (In-Place!).
// =================================================================================================

public class QuickSort {

    public void quickSort(int[] arr, int low, int high) {
        // base case
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(arr, low, high);

        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
    }

    private int partition(int[] arr, int low, int high) {
        int randIdx = low + (int) (Math.random() * (high - low + 1));
        int t = arr[low];
        arr[low] = arr[randIdx];
        arr[randIdx] = t;

        int pivot = arr[low];
        int count = 0;
        for (int i = low + 1; i <= high; i++) {
            if (pivot >= arr[i]) {
                count++;
            }
        }
        int pivotIndex = low + count;
        arr[low] = arr[pivotIndex];
        arr[pivotIndex] = pivot;

        int x = low, y = high;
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

    public static void main(String[] args) {
        QuickSort solver = new QuickSort();

        int[] arr1 = {4, 1, 3, 9, 7};
        solver.quickSort(arr1, 0, arr1.length - 1);
        System.out.println("Test 1: " + Arrays.toString(arr1) + " (Expected: [1, 3, 4, 7, 9])");

        int[] arr2 = {2, 1, 6, 10, 4, 1, 3, 9, 7};
        solver.quickSort(arr2, 0, arr2.length - 1);
        System.out.println("Test 2: " + Arrays.toString(arr2) + " (Expected: [1, 1, 2, 3, 4, 6, 7, 9, 10])");
    }
}
