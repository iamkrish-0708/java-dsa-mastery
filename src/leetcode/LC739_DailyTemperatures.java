package leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;

public class LC739_DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        ArrayDeque<Integer> st = new ArrayDeque<>();
        int[] ans = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            if (st.isEmpty()) {
                st.push(i);
                continue;
            } else {
                while (!st.isEmpty()) {
                    if (temperatures[st.peek()] < temperatures[i]) {
                        ans[st.peek()] = i - st.peek();
                        st.pop();
                    } else {
                        st.push(i);
                        break;
                    }
                }
                st.push(i);
            }
        }
        return ans;
    }

    public int[] dailyTemperaturesClean(int[] temperatures) {
        ArrayDeque<Integer> st = new ArrayDeque<>();
        int[] ans = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            while (!st.isEmpty() && temperatures[st.peek()] < temperatures[i]) {
                int prev = st.pop();
                ans[prev] = i - prev;
            }
            st.push(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        LC739_DailyTemperatures sol = new LC739_DailyTemperatures();
        int[][] tests = {
            {73, 74, 75, 71, 69, 72, 76, 73},
            {30, 40, 50, 60},
            {30, 60, 90}
        };
        int[][] expected = {
            {1, 1, 4, 2, 1, 1, 0, 0},
            {1, 1, 1, 0},
            {1, 1, 0}
        };
        for (int i = 0; i < tests.length; i++) {
            int[] res1 = sol.dailyTemperatures(tests[i]);
            int[] res2 = sol.dailyTemperaturesClean(tests[i]);
            System.out.println("Test " + (i + 1) + ": " + Arrays.toString(res1)
                    + " | clean: " + Arrays.toString(res2)
                    + " (Expected: " + Arrays.toString(expected[i]) + ")");
        }
    }
}
