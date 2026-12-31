package leetcode;

import java.util.ArrayList;
import java.util.List;

public class LC1441_BuildAnArrayWithStackOperations {

    public List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList<>();
        int prev = 0;
        for (int num : target) {
            if ((num - prev) == 0 || (num - prev) == 1) {
                ans.add("Push");
                prev = num;
            } else {
                int missingNumbers = num - prev - 1;
                while (missingNumbers > 0) {
                    ans.add("Push");
                    ans.add("Pop");
                    missingNumbers--;
                }
                ans.add("Push");
                prev = num;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        LC1441_BuildAnArrayWithStackOperations sol = new LC1441_BuildAnArrayWithStackOperations();
        System.out.println("Test 1: " + sol.buildArray(new int[]{1, 3}, 3));
        System.out.println("Test 2: " + sol.buildArray(new int[]{1, 2, 3}, 3));
        System.out.println("Test 3: " + sol.buildArray(new int[]{1, 2}, 4));
    }
}
