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

    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode head1=new ListNode(10);
        head1.next=head;
        ListNode prev=head1;
        if(head==null || head.next==null){
            return head;
        }
        for(int i=1;i<left;i++){
            prev=prev.next;
            
        }
        ListNode curr=prev.next;
        ListNode pre=null;
        ListNode ag=null;
        ListNode tem=prev.next;
        for(int i=0;i<=right-left;i++){
            ag=curr.next;
            curr.next=pre;
            pre=curr;
            curr=ag;
        }
        prev.next=pre;
        tem.next=curr;
        return head1.next;


    }
}