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
    int count=0;
    void PPP(TreeNode root,int[]a){
        if(root==null){
            return;
        }
        a[root.val]++;
        if(root.left==null  && root.right==null){
            int oddfreq=0;
            for(int i=0;i<a.length;i++){
                if(a[i]%2!=0){
                    oddfreq++;
                }
            }
            if(oddfreq<=1){
                count++;
            }
        }
        PPP(root.left,a);
        PPP(root.right,a);
        a[root.val]--;
        
    }
    public int pseudoPalindromicPaths (TreeNode root) {
        int[] a=new int[10];
        PPP(root,a);
        return count;
    }
}
