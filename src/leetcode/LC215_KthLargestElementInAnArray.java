package leetcode;

import java.util.PriorityQueue;

// LeetCode #215 - Kth Largest Element in an Array
// Difficulty: Medium (Top Interview 150)
// Problem: Given an integer array nums and an integer k, return the kth largest element in the array.
//          Note that it is the kth largest element in the sorted order, not the kth distinct element.
//          Can you solve it without sorting?
//
// =================================================================================================
// 💡 TECHNIQUE: QUICKSELECT (LECTURE 77 PARTITIONING) & COUNTING / HEAP ALTERNATIVES
// =================================================================================================
// - Mechanics & Insights:
//     1. Approach 1 (Randomized QuickSelect — Krish's Accepted Solve, 2191 ms):
//        Target sorted index for kth largest is (nums.length - k).
//        Reuse Quick Sort's randomized partition() to place pivot at pivotIndex:
//        - If pivotIndex == target: return nums[pivotIndex].
//        - Else recurse strictly into ONE half (left or right).
//        Note: Runs in O(N) average time, but hits O(N^2) on LC 215's all-duplicate 10^5 test case.
//     2. Approach 2 (Min-Heap of Size k — O(N log k)):
//        Maintain a PriorityQueue of size k; poll whenever size > k. Root is the kth largest!
//     3. Approach 3 (Counting Sort Frequency Array — 2-3 ms Beats 99%):
//        Since -10^4 <= nums[i] <= 10^4, count frequencies and walk backwards from max to min.
//
// Complexity:
//   - QuickSelect: O(N) Average Time, O(N^2) Worst Case (all duplicates), O(log N) Stack Space.
//   - Min-Heap: O(N log k) Time, O(k) Space.
//   - Counting Sort: O(N + K) Time, O(K) Space.
// =================================================================================================

public class LC215_KthLargestElementInAnArray {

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
        int pivotIndex = start + count;

        arr[start] = arr[pivotIndex];
        arr[pivotIndex] = pivot;

        int x = start, y = end;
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

    static int quickSelect(int[] nums, int start, int end, int target) {
        int pivotIndex = partition(nums, start, end);
        if (pivotIndex == target) {
            return nums[pivotIndex];
        } else if (pivotIndex < target) {
            return quickSelect(nums, pivotIndex + 1, end, target);
        } else {
            return quickSelect(nums, start, pivotIndex - 1, target);
        }
    }

    // Approach 1: Randomized QuickSelect (Krish's Accepted Solve - 2191 ms)
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }

    // Approach 2: Min-Heap of Size k (O(N log k))
    public int findKthLargestHeap(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            pq.offer(num);
            if (pq.size() > k) {
                pq.poll();
            }
        }
        return pq.peek();
    }

    public static void main(String[] args) {
        LC215_KthLargestElementInAnArray solver = new LC215_KthLargestElementInAnArray();

        // Test 1: [3, 2, 1, 5, 6, 4], k = 2 -> 5
        System.out.println("Test 1 QuickSelect: " + solver.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) + " (Expected: 5)");
        System.out.println("Test 1 MinHeap:     " + solver.findKthLargestHeap(new int[]{3, 2, 1, 5, 6, 4}, 2) + " (Expected: 5)");

        // Test 2: [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4 -> 4
        System.out.println("Test 2 QuickSelect: " + solver.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4) + " (Expected: 4)");
    }
}
