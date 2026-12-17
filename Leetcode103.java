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

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        boolean lefttoright=true;
        while(!q.isEmpty()){
            int size = q.size();

            List<Integer> list = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode head=q.poll();
                if(lefttoright){
                    list.add(head.val);
                }
                else{
                    list.add(0,head.val);
                }
                if(head.left!=null){
                    q.offer(head.left);
                }
                if(head.right!=null){
                    q.offer(head.right);
                }
               
            }
            ans.add(list);
            lefttoright=!lefttoright;
        }
       return ans;
    }
}
