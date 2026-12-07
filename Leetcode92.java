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

        if(left==right){
            return head;
        }

        ListNode dummy=new ListNode(0);
        dummy.next=head;
        
        ListNode prev=dummy;
        int i=1;
        while(i<left){
           
            prev=prev.next;
            i++;
        }
        ListNode temp=prev.next;
        

        int j=0;
        while(j<right-left){
         
            ListNode next=temp.next;

            temp.next=next.next;
            next.next=prev.next;
            prev.next=next;

            j++;

        }

        return dummy.next;
    }
}
