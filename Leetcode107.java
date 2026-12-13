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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>>fans=new ArrayList<>();
        if(root==null){
            return fans;
        }
       
        Queue<TreeNode>q=new LinkedList<TreeNode>();
        q.offer(root);
        while(!q.isEmpty()){
            List<Integer>ans=new ArrayList<>();
            int size = q.size();

            for(int i=0;i<size;i++){
                TreeNode x=q.poll();
                
                ans.add(x.val);
                if(x.left!=null){
                    q.offer(x.left);
                }
                if(x.right!=null){
                    q.offer(x.right);
                }
            }
            fans.add(0,ans);
        }
        return fans;
    }
}
