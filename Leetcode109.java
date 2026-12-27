class Solution {

    ListNode getMiddle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while(fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        if(prev != null) {
            prev.next = null;
        }

        return slow;
    }

    public TreeNode sortedListToBST(ListNode head) {

        if(head == null) {
            return null;
        }

        ListNode mid = getMiddle(head);

        TreeNode root = new TreeNode(mid.val);

        if(head == mid) {
            return root;
        }

        root.left = sortedListToBST(head);
        root.right = sortedListToBST(mid.next);

        return root;
    }
}
