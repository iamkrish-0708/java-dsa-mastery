package leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;

public class LC901_OnlineStockSpan {

    static class StockSpanner {
        private ArrayDeque<int[]> st;

        public StockSpanner() {
            st = new ArrayDeque<>();
        }

        public int next(int price) {
            int span = 1;
            while (!st.isEmpty() && st.peek()[0] <= price) {
                span += st.pop()[1];
            }
            st.push(new int[]{price, span});
            return span;
        }
    }

    public static void main(String[] args) {
        StockSpanner spanner = new StockSpanner();
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] expected = {1, 1, 1, 2, 1, 4, 6};
        int[] actual = new int[prices.length];
        for (int i = 0; i < prices.length; i++) {
            actual[i] = spanner.next(prices[i]);
        }
        System.out.println("Test 1: " + Arrays.toString(actual) + " (Expected: " + Arrays.toString(expected) + ")");
    }
}
