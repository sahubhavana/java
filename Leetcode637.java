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
    public List<Double> averageOfLevels(TreeNode root) {
       List<Double> fans = new ArrayList<>();
        Queue<TreeNode>q=new LinkedList<TreeNode>();

        q.offer(root);

        while(!q.isEmpty()){
            ArrayList<Integer>l=new ArrayList<>();
            int x=q.size();
            for(int i=0;i<x;i++){
                TreeNode head=q.poll();
                l.add(head.val);
                if(head.left!=null){
                    q.offer(head.left);
                
                }
                if(head.right!=null){
                    q.offer(head.right);
                }
            }
            double sum = 0;
            for (int s : l) {
            sum += s;
            }
            double avg =sum/l.size();
            fans.add(avg);
        }
        return fans;   
    }
}
