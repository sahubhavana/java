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
    void store(TreeNode root,Queue<TreeNode>st){
        if(root==null){
            return;
        }
        st.offer(root);
        store(root.left,st);
        store(root.right,st);
    }
    public void flatten(TreeNode root) {
       Queue<TreeNode> st = new LinkedList<>();
        //Stack<TreeNode>st1=new Stack<>();
         store(root,st);
        // while(!st.isEmpty()){
        //     st1.push(st.pop());
        // }
   
        while(!st.isEmpty()){
            TreeNode x=st.poll();
            x.left=null;
            if(!st.isEmpty()){
               x.right=st.peek();
            }
            else{
                x.right=null;
            }
        }
       
    }
}
