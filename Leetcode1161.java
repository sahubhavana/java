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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        int maxsum = Integer.MIN_VALUE;
        int level=0;
        int ans=1;
        while(!q.isEmpty()){
            
            int sum=0;
            int s=q.size();
            level++;
            for(int i=0;i<s;i++){
                TreeNode head=q.poll();
                sum=sum+head.val;
                
                if(head.left!=null){
                    q.offer(head.left);
                }
                if(head.right!=null){
                    q.offer(head.right);
                }
            }
            if(sum>maxsum){
                maxsum=sum;
                ans=level;
            }
        }
        return ans;
    }
}
