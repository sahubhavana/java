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
    public int pairSum(ListNode head) {
        int len=0;
        ListNode temp=head;
        while(temp!=null){
            len++;
            temp=temp.next;
        }
        ListNode slow=head;
        ListNode fast=head;
        while(slow!=null || fast!=null){
            slow=slow.next;
            fast=fast.next;
            if(fast!=null){
                fast=fast.next;
            }
        }
        ListNode temp1=slow;
        ListNode prev=null;
        while(temp1!=null){
            ListNode temp2=temp1.next;
            temp1.next=prev;
            prev=temp1;
            temp1=temp2;
        }
        ListNode temp3=prev;
        ListNode ttemp=head;
        int max=-1;
        int i=0;
        while(i!=len/2){
            int sum=ttemp.val+temp3.val;
            max=Math.max(sum,max);
            ttemp=ttemp.next;
            temp3=temp3.next;
            i++;
        }
        return max;
    }
}
