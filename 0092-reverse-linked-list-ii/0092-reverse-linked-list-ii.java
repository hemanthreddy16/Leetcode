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
    public ListNode reverseBetween(ListNode head, int m, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode before = dummy;

        for (int i = 1; i < m; i++) {
            before = before.next;
        }

        ListNode current = before.next;
        ListNode start = current;
        ListNode prev = null;

        
        for (int i = 0; i < n - m + 1; i++) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

     
        before.next = prev;
        start.next = current;

        return dummy.next;
    }
}