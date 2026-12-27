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
    StringBuilder sb = new StringBuilder();
    void solve(TreeNode root){
        if(root==null){
            return;
        }
        sb.append(root.val);
        if(root.left==null && root.right==null){
            int num = Integer.parseInt(sb.toString());
            sum=sum+num;
        }
        solve(root.left);
        solve(root.right);

        //bactrack 
        sb.deleteCharAt(sb.length() - 1);
    }
    public int sumNumbers(TreeNode root) {
        solve(root);
        return sum;
    }
}
