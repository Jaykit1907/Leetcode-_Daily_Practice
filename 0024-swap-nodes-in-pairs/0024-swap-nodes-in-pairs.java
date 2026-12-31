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
        ListNode head1=new ListNode(10);
        ListNode temp1=head1;

        if(head==null || head.next==null){
            return head;
        }
        ListNode even=head;
        ListNode odd=head;
        while(odd!=null && odd.next!=null){
            even=odd.next;
            temp1.next=even;
            temp1=temp1.next;

            ListNode previous=odd;
          odd=even.next;


            temp1.next=previous;
            temp1=temp1.next;
          
            
        }

        temp1.next=odd;
        return head1.next;
    }
}