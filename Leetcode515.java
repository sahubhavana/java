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
    public List<Integer> largestValues(TreeNode root) {
        ArrayList<Integer>l=new ArrayList<>();
        Queue<TreeNode>q=new LinkedList<>();
        if(root==null){
            return l;
        }
        
   
        q.offer(root);
        while(!q.isEmpty()){
            int max = Integer.MIN_VALUE;
            int x=q.size();
            for(TreeNode s : q) {
            max = Math.max(max, s.val);
            }
            l.add(max);
            for(int i=0;i<x;i++){
                TreeNode head=q.poll();
                 if(head.left!=null){
                    q.offer(head.left);
                }
                if(head.right!=null){
                  q.offer(head.right);
                }
            }

        }
        return l;
    }
}
