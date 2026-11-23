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
        // Edge cases: empty list, single node, or no rotation needed
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // 1. Find the length of the list and locate the original tail
        ListNode tail = head;
        int length = 1;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // 2. Optimize k since rotating by 'length' brings the list back to original
        k = k % length;
        if (k == 0) {
            return head;
        }

        // 3. Connect the tail to the head to make it a circular linked list
        tail.next = head;

        // 4. Find the new tail: it is (length - k - 1) steps from the head
        ListNode newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }

        // 5. The node after newTail is the new head; break the circle
        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}