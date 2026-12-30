package leetcode;

import java.util.ArrayDeque;

public class LC1598_CrawlerLogFolder {

    public int minOperations(String[] logs) {
        ArrayDeque<String> st = new ArrayDeque<>();
        for (String str : logs) {
            if (str.equals("./")) {
                continue;
            } else if (str.equals("../")) {
                if (!st.isEmpty()) {
                    st.pop();
                } else {
                    continue;
                }
            } else {
                st.push(str);
            }
        }
        return st.size();
    }

    public static void main(String[] args) {
        LC1598_CrawlerLogFolder sol = new LC1598_CrawlerLogFolder();
        String[][] tests = {
            {"d1/", "d2/", "../", "d21/", "./"},
            {"d1/", "d2/", "./", "d3/", "../", "d31/"},
            {"d1/", "../", "../", "../"}
        };
        int[] expected = {2, 3, 0};
        for (int i = 0; i < tests.length; i++) {
            int res = sol.minOperations(tests[i]);
            System.out.println("Test " + (i + 1) + ": " + res + " (Expected: " + expected[i] + ")");
        }
    }
}
