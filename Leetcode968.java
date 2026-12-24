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
    int cameras=0;
    int dfs(TreeNode root){
        if(root==null){
            return 2;
        }
        int left=dfs(root.left);
        int right=dfs(root.right);

        /// 1.no node in left or right can have camera then current node can have camera 
         if(left==0 || right==0){
            cameras++;
            return 1;
         }
        // 2 if any left or right node can have camera mean that node is already monitor so no need to camera
         if(left==1 || right==1){
            return 2;
         }
         
         // 3.if node need camera 
         return 0;

    }
    public int minCameraCover(TreeNode root) {
        if (dfs(root) == 0) {
            cameras++;
        }

        return cameras;
    }
}
