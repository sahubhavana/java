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
    TreeNode dn(TreeNode root,int key){
        if(root==null){
            return null;
        }

        if(root.val<key){
            root.right=dn(root.right,key);
        }
        else if(root.val>key){
            root.left=dn(root.left,key);
        }
        else{
            // no left child 
             if(root.left==null){
                return root.right;
             }
             //no right child 
             if(root.right==null){
                return root.left;
             }

             // both child 

            TreeNode temp = root.right;

            while (temp.left != null) {
                temp = temp.left;
            }

            root.val = temp.val;

            root.right = dn(root.right, temp.val);
        }
        
        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        return dn(root,key);
    }
}
