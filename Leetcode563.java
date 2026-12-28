/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int sum=0;
    int ft(TreeNode root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return root.val;
        }
        int left=ft(root.left);
        int right=ft(root.right);
        sum=sum+Math.abs(left-right);
        return root.val+left+right;
       
    }
    public int findTilt(TreeNode root) {
        ft(root);
        return sum;
       
    }
}
