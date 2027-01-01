package leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;

public class LC1019_NextGreaterNodeInLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static int getSize(ListNode head) {
        int size = 0;
        while (head != null) {
            size++;
            head = head.next;
        }
        return size;
    }

    public int[] nextLargerNodes(ListNode head) {
        int size = getSize(head);
        int[] ans = new int[size];
        ArrayDeque<ListNode> st = new ArrayDeque<>();
        ArrayDeque<Integer> index = new ArrayDeque<>();
        int idx = 0;
        while (head != null) {
            if (st.isEmpty()) {
                st.push(head);
                index.push(idx);
            } else {
                while (!st.isEmpty()) {
                    if (head.val <= st.peek().val) {
                        st.push(head);
                        index.push(idx);
                        break;
                    } else {
                        ans[index.pop()] = head.val;
                        st.pop();
                        if (st.isEmpty()) {
                            st.push(head);
                            index.push(idx);
                            break;
                        }
                    }
                }
            }
            head = head.next;
            idx++;
        }
        return ans;
    }

    private static ListNode buildList(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : vals) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        LC1019_NextGreaterNodeInLinkedList sol = new LC1019_NextGreaterNodeInLinkedList();
        int[][] tests = {
            {2, 1, 5},
            {2, 7, 4, 3, 5},
            {1, 7, 5, 1, 9, 2, 5, 1}
        };
        int[][] expected = {
            {5, 5, 0},
            {7, 0, 5, 5, 0},
            {7, 9, 9, 9, 0, 5, 0, 0}
        };
        for (int i = 0; i < tests.length; i++) {
            int[] res = sol.nextLargerNodes(buildList(tests[i]));
            System.out.println("Test " + (i + 1) + ": " + Arrays.toString(res) + " (Expected: " + Arrays.toString(expected[i]) + ")");
        }
    }
}
