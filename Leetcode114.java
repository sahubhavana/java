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
    void store(TreeNode root,Stack<TreeNode>st){
        if(root==null){
            return;
        }
        st.push(root);
        store(root.left,st);
        store(root.right,st);
    }
    public void flatten(TreeNode root) {
        Stack<TreeNode>st=new Stack<>();
        Stack<TreeNode>st1=new Stack<>();
         store(root,st);
        while(!st.isEmpty()){
            st1.push(st.pop());
        }
   
        while(!st1.isEmpty()){
            TreeNode x=st1.pop();
            x.left=null;
            if(!st1.isEmpty()){
               x.right=st1.peek();
            }
            else{
                x.right=null;
            }
        }
       
    }
}
