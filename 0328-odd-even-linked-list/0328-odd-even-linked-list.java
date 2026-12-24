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
    public ListNode oddEvenList(ListNode head) {
        ListNode odd=new ListNode(10);
        ListNode oddtemp=odd;
        ListNode even=new ListNode(10);
        ListNode eventemp=even;
        ListNode temp=head;
        while(temp!=null){

            oddtemp.next=temp;
            oddtemp=oddtemp.next;
            temp=temp.next;

            if(temp!=null){
                eventemp.next=temp;
                eventemp=eventemp.next;
                temp=temp.next;
            }

        }
        if(temp==null){
            eventemp.next=null;
        }
        oddtemp.next=even.next;

        return odd.next;
        
    }
}