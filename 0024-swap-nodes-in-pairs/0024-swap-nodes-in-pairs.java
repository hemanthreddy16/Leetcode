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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode grpprev=dummy;
        while(true){
            ListNode kth=grpprev;
        for(int i=0;i<2 && kth!=null ;i++){
             kth=kth.next;

        }
        if(kth==null){
            break;
        }
        ListNode grpnext=kth.next;
        ListNode curr=grpprev.next;
        ListNode prev=null;
        while(curr!=grpnext){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;

        }
        ListNode temp=grpprev.next;
        grpprev.next=prev;
        temp.next=grpnext;
        grpprev=temp;
        
    }return dummy.next;
        
    }
}