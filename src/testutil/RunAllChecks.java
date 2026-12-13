package testutil;

import leetcode.*;
import java.util.*;

public class RunAllChecks {

    private static List<String> normalizeNestedIntLists(List<List<Integer>> lists) {
        List<String> out = new ArrayList<>();
        for (List<Integer> inner : lists) {
            List<Integer> copy = new ArrayList<>(inner);
            Collections.sort(copy);
            out.add(copy.toString());
        }
        Collections.sort(out);
        return out;
    }

    private static List<String> normalizeNestedOrderMatters(List<List<Integer>> lists) {
        List<String> out = new ArrayList<>();
        for (List<Integer> inner : lists) {
            out.add(inner.toString());
        }
        Collections.sort(out);
        return out;
    }

    public static void main(String[] args) {
        // 1. LC11 Container With Most Water
        LC11_ContainerWithMostWater lc11 = new LC11_ContainerWithMostWater();
        TestUtil.check("LC11 ex1", lc11.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}), 49);
        TestUtil.check("LC11 ex2", lc11.maxArea(new int[]{1, 1}), 1);
        TestUtil.check("LC11 zeros", lc11.maxArea(new int[]{0, 0}), 0);

        // 2. LC53 Maximum Subarray
        LC53_MaximumSubarray lc53 = new LC53_MaximumSubarray();
        TestUtil.check("LC53 ex1", lc53.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6);
        TestUtil.check("LC53 single", lc53.maxSubArray(new int[]{1}), 1);
        TestUtil.check("LC53 allNeg", lc53.maxSubArray(new int[]{-5, -2, -9}), -2);

        // 3. LC75 Sort Colors
        LC75_SortColors lc75 = new LC75_SortColors();
        int[] a75 = {2, 0, 2, 1, 1, 0};
        lc75.sortColors(a75);
        TestUtil.check("LC75 ex1", a75, new int[]{0, 0, 1, 1, 2, 2});
        int[] b75 = {2, 0, 1};
        lc75.sortColors(b75);
        TestUtil.check("LC75 ex2", b75, new int[]{0, 1, 2});
        int[] c75 = {1};
        lc75.sortColors(c75);
        TestUtil.check("LC75 single", c75, new int[]{1});

        // 4. LC121 Best Time to Buy and Sell Stock
        LC121_BestTimeToBuyAndSellStock lc121 = new LC121_BestTimeToBuyAndSellStock();
        TestUtil.check("LC121 ex1", lc121.maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 5);
        TestUtil.check("LC121 falling", lc121.maxProfit(new int[]{7, 6, 4, 3, 1}), 0);
        TestUtil.check("LC121 single", lc121.maxProfit(new int[]{5}), 0);

        // 5. LC128 Longest Consecutive Sequence
        LC128_LongestConsecutiveSequence lc128 = new LC128_LongestConsecutiveSequence();
        TestUtil.check("LC128 ex1", lc128.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}), 4);
        TestUtil.check("LC128 dups", lc128.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9);
        TestUtil.check("LC128 empty", lc128.longestConsecutive(new int[]{}), 0);

        // 6. LC153 Find Minimum in Rotated Sorted Array
        LC153_FindMinimumInRotatedSortedArray lc153 = new LC153_FindMinimumInRotatedSortedArray();
        TestUtil.check("LC153 ex1", lc153.findMin(new int[]{3, 4, 5, 1, 2}), 1);
        TestUtil.check("LC153 unrotated", lc153.findMin(new int[]{11, 13, 15, 17}), 11);
        TestUtil.check("LC153 single", lc153.findMin(new int[]{42}), 42);

        // 7. LC189 Rotate Array
        LC189_RotateArray lc189 = new LC189_RotateArray();
        int[] a189 = {1, 2, 3, 4, 5, 6, 7};
        lc189.rotate(a189, 3);
        TestUtil.check("LC189 ex1", a189, new int[]{5, 6, 7, 1, 2, 3, 4});
        int[] b189 = {-1, -100, 3, 99};
        lc189.rotate(b189, 2);
        TestUtil.check("LC189 neg", b189, new int[]{3, 99, -1, -100});
        int[] c189 = {1, 2};
        lc189.rotate(c189, 5);
        TestUtil.check("LC189 k>n", c189, new int[]{2, 1});

        // 8. LC238 Product of Array Except Self
        LC238_ProductOfArrayExceptSelf lc238 = new LC238_ProductOfArrayExceptSelf();
        TestUtil.check("LC238 ex1", lc238.productExceptSelf(new int[]{1, 2, 3, 4}), new int[]{24, 12, 8, 6});
        TestUtil.check("LC238 zero", lc238.productExceptSelf(new int[]{-1, 1, 0, -3, 3}), new int[]{0, 0, 9, 0, 0});
        TestUtil.check("LC238 twoZeros", lc238.productExceptSelf(new int[]{0, 4, 0}), new int[]{0, 0, 0});

        // 9. LC283 Move Zeroes
        LC283_MoveZeroes lc283 = new LC283_MoveZeroes();
        int[] a283 = {0, 1, 0, 3, 12};
        lc283.moveZeroes(a283);
        TestUtil.check("LC283 ex1", a283, new int[]{1, 3, 12, 0, 0});
        int[] b283 = {0};
        lc283.moveZeroes(b283);
        TestUtil.check("LC283 single0", b283, new int[]{0});
        int[] c283 = {1, 2, 3};
        lc283.moveZeroes(c283);
        TestUtil.check("LC283 noZeros", c283, new int[]{1, 2, 3});

        // 10. LC33 Search in Rotated Sorted Array
        LC33_SearchInRotatedSortedArray lc33 = new LC33_SearchInRotatedSortedArray();
        TestUtil.check("LC33 found", lc33.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0), 4);
        TestUtil.check("LC33 absent", lc33.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3), -1);
        TestUtil.check("LC33 single", lc33.search(new int[]{1}, 0), -1);

        // 11. LC34 Find First and Last Position of Element in Sorted Array
        LC34_FindFirstAndLastPositionOfElementInSortedArray lc34 = new LC34_FindFirstAndLastPositionOfElementInSortedArray();
        TestUtil.check("LC34 ex1", lc34.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8), new int[]{3, 4});
        TestUtil.check("LC34 absent", lc34.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6), new int[]{-1, -1});
        TestUtil.check("LC34 empty", lc34.searchRange(new int[]{}, 0), new int[]{-1, -1});

        // 12. LC39 Combination Sum
        LC39_CombinationSum lc39 = new LC39_CombinationSum();
        TestUtil.check("LC39 ex1",
                normalizeNestedIntLists(lc39.combinationSum(new int[]{2, 3, 6, 7}, 7)),
                Arrays.asList("[2, 2, 3]", "[7]"));
        TestUtil.check("LC39 none", lc39.combinationSum(new int[]{2}, 1).size(), 0);

        // 13. LC46 Permutations
        LC46_Permutations lc46 = new LC46_Permutations();
        TestUtil.check("LC46 count", lc46.permute(new int[]{1, 2, 3}).size(), 6);
        TestUtil.check("LC46 ex2",
                normalizeNestedOrderMatters(lc46.permute(new int[]{0, 1})),
                Arrays.asList("[0, 1]", "[1, 0]"));
        TestUtil.check("LC46 single", lc46.permute(new int[]{1}).size(), 1);

        // 14. LC51 N-Queens
        LC51_NQueens lc51 = new LC51_NQueens();
        TestUtil.check("LC51 n=4", lc51.solveNQueens(4).size(), 2);
        TestUtil.check("LC51 n=1", lc51.solveNQueens(1).size(), 1);
        TestUtil.check("LC51 n=2", lc51.solveNQueens(2).size(), 0);

        // 15. LC78 Subsets
        LC78_Subsets lc78 = new LC78_Subsets();
        TestUtil.check("LC78 count", lc78.subsets(new int[]{1, 2, 3}).size(), 8);
        TestUtil.check("LC78 single",
                normalizeNestedIntLists(lc78.subsets(new int[]{0})),
                Arrays.asList("[0]", "[]"));

        // 16. LC875 Koko Eating Bananas
        LC875_KokoEatingBananas lc875 = new LC875_KokoEatingBananas();
        TestUtil.check("LC875 ex1", lc875.minEatingSpeed(new int[]{3, 6, 7, 11}, 8), 4);
        TestUtil.check("LC875 ex2", lc875.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5), 30);
        TestUtil.check("LC875 ex3", lc875.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6), 23);

        // 17. LC1011 Capacity To Ship Packages Within D Days
        LC1011_CapacityToShipPackagesWithinDDays lc1011 = new LC1011_CapacityToShipPackagesWithinDDays();
        TestUtil.check("LC1011 ex1", lc1011.shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5), 15);
        TestUtil.check("LC1011 ex2", lc1011.shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3), 6);
        TestUtil.check("LC1011 ex3", lc1011.shipWithinDays(new int[]{1, 2, 3, 1, 1}, 4), 3);

        // 18. LC410 Split Array Largest Sum
        LC410_SplitArrayLargestSum lc410 = new LC410_SplitArrayLargestSum();
        TestUtil.check("LC410 ex1", lc410.splitArray(new int[]{7, 2, 5, 10, 8}, 2), 18);
        TestUtil.check("LC410 ex2", lc410.splitArray(new int[]{1, 2, 3, 4, 5}, 2), 9);
        TestUtil.check("LC410 single", lc410.splitArray(new int[]{5}, 1), 5);

        // 19. LC912 Sort an Array
        LC912_SortAnArray lc912 = new LC912_SortAnArray();
        TestUtil.check("LC912 ex1", lc912.sortArray(new int[]{5, 2, 3, 1}), new int[]{1, 2, 3, 5});
        TestUtil.check("LC912 dups", lc912.sortArray(new int[]{5, 1, 1, 2, 0, 0}), new int[]{0, 0, 1, 1, 2, 5});
        TestUtil.check("LC912 neg", lc912.sortArray(new int[]{-4, 0, 7, -1}), new int[]{-4, -1, 0, 7});

        // 20. LC136 Single Number
        LC136_SingleNumber lc136 = new LC136_SingleNumber();
        TestUtil.check("LC136 ex1", lc136.singleNumber(new int[]{2, 2, 1}), 1);
        TestUtil.check("LC136 ex2", lc136.singleNumber(new int[]{4, 1, 2, 1, 2}), 4);
        TestUtil.check("LC136 neg", lc136.singleNumber(new int[]{-1}), -1);

        TestUtil.printSummaryAndExitIfFailed();
    }
}
