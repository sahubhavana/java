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
    int postidx;
    int search(int[] inorder,int left,int right,int value){
        for(int i=left;i<=right;i++){
            if(inorder[i]==value){
                return i;
            }
        }
        return -1;
    }
    TreeNode buildtree(int[] inorder, int[] postorder,int left,int right){
        if(left>right){
            return null;
        }
        TreeNode root=new TreeNode(postorder[postidx]);
       
        int idx=search(inorder,left,right,postorder[postidx]);
        postidx--;
        root.right=buildtree(inorder,postorder,idx+1,right);
        root.left=buildtree(inorder,postorder,left,idx-1);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        postidx=inorder.length-1;
        return buildtree(inorder,postorder,0,inorder.length-1);
    }
}
