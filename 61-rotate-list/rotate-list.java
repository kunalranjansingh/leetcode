/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (k == 0) {
            return head;
        }

        if (head == null || head.next == null) {
            return head;
        }

        // Find tail and size
        ListNode tail = null;
        int size = 0;

        ListNode curr = head;

        while (curr != null) {
            tail = curr;
            size++;
            curr = curr.next;
        }

        // Make circular list
        tail.next = head;
        int newK = k % size;

        if (newK == 0) {
            tail.next = null;
            return head;
        }

        int diff = size - newK;

        int i = 0;
        curr = head;

        while (i < diff - 1) {
            curr = curr.next;
            i++;
        }

        ListNode newHead = curr.next;
        curr.next = null;

        return newHead;
    }
}