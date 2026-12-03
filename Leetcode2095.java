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
    public ListNode deleteMiddle(ListNode head) {
        if(head == null || head.next == null) {
            return null;
        }

        ListNode temp=head;
        int len=0;
        while(temp!=null){
            len=len+1;
            temp=temp.next;
        }
       
        int x=len/2-1;
    
        ListNode temp1=head;
        while(x>0){
            temp1=temp1.next;
            x--;
        }
     

        
        temp1.next=temp1.next.next;
        
        return head;
    }
}
