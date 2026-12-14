package leetcode;

// =================================================================================================
// Title:      LeetCode #234 - Palindrome Linked List
// Difficulty: Easy
// Topics:     Linked List, Two Pointers, Recursion
// Link:       https://leetcode.com/problems/palindrome-linked-list/
// Approach:   Slow/Fast Middle Split + Recursive Second-Half Reversal + Two-Half Comparison
// Complexity: Time: O(N) | Space: O(N) recursion stack (O(1) heap space)
// Pitfalls:   Guard single-node list (head.next == null -> true) before scanning for temp.next == mid,
//             and sever the first half (temp.next = null) before reversing the second half.
// =================================================================================================

public class LC234_PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static ListNode midNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    static ListNode revLL(ListNode prev, ListNode curr) {
        if (curr == null) {
            return prev;
        }
        ListNode forward = curr.next;
        curr.next = prev;
        prev = curr;
        curr = forward;
        return revLL(prev, curr);
    }

    // Approach: Middle Split + Second-Half Reversal (Krish's Accepted Solve - 8 ms)
    public boolean isPalindrome(ListNode head) {
        if (head.next == null) {
            return true;
        }
        // get middle node
        ListNode mid = midNode(head);
        // separate linked list
        ListNode temp = head;
        while (temp.next != mid) {
            temp = temp.next;
        }
        temp.next = null;
        // reverse second half
        ListNode head2 = revLL(null, mid);
        // compare
        while (head != null && head2 != null) {
            if (head.val != head2.val) {
                return false;
            }
            head = head.next;
            head2 = head2.next;
        }
        return true;
    }

    public static void main(String[] args) {
        LC234_PalindromeLinkedList solver = new LC234_PalindromeLinkedList();

        ListNode h1 = new ListNode(1, new ListNode(2, new ListNode(2, new ListNode(1))));
        System.out.println("Test 1 [1,2,2,1]: " + solver.isPalindrome(h1) + " (Expected: true)");

        ListNode h2 = new ListNode(1, new ListNode(2));
        System.out.println("Test 2 [1,2]: " + solver.isPalindrome(h2) + " (Expected: false)");

        ListNode h3 = new ListNode(1, new ListNode(1, new ListNode(2, new ListNode(1))));
        System.out.println("Test 3 [1,1,2,1]: " + solver.isPalindrome(h3) + " (Expected: false)");

        ListNode h4 = new ListNode(5);
        System.out.println("Test 4 [5]: " + solver.isPalindrome(h4) + " (Expected: true)");
    }
}
