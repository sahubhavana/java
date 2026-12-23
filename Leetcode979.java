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
    int move=0;
    int Dc(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=Dc(root.left);
        int right=Dc(root.right);
        move+=Math.abs(left)+Math.abs(right);
        return root.val+left+right-1;
    }
    public int distributeCoins(TreeNode root) {
        int x=Dc(root);
        return move;
    
    }
}
