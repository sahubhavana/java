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
    public void pathsumnode(TreeNode root,int targetSum,int sum,ArrayList<Integer>l,List<List<Integer>>fans){
        if(root==null){
            return;
        }
        l.add(root.val);
        if((root.left==null && root.right==null)){
        if(sum+root.val==targetSum){
            fans.add(new ArrayList<>(l));
            
        }
        }
        else{
        pathsumnode(root.left,targetSum,sum+root.val,l,fans);
        pathsumnode(root.right,targetSum,sum+root.val,l,fans);
        }
        // Backtracking
        l.remove(l.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>>fans=new ArrayList<>();
        ArrayList<Integer>l=new ArrayList<>();
        int sum=0;
       
        pathsumnode(root,targetSum,sum,l,fans);
        return fans;
    }
}
