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
    int robber(TreeNode root){
        if(root==null){
            return 0;
        }
        int rob=root.val;
        if(root.left!=null){
            rob+=robber(root.left.left);
            rob+=robber(root.left.right);
        }
        if(root.right!=null){
            rob+=robber(root.right.left);
            rob+=robber(root.right.right);
        }
        int skip=robber(root.left)+robber(root.right);
        return Math.max(rob,skip);
    }
    public int rob(TreeNode root) {
        return robber(root);
    }
}
