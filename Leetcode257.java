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

    public void path(TreeNode root,List<String>l,StringBuilder sb){
        if(root==null){
            return;
    }
    int len=sb.length();

    if(sb.length()>0){
        sb.append("->");
    }
    sb.append(root.val);
        if(root.left==null && root.right==null){
            l.add(sb.toString());
            
        }
        else{
        path(root.left,l,sb);
        path(root.right,l,sb);
        }
       sb.setLength(len);
    }

    public List<String> binaryTreePaths(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        ArrayList<String>l=new ArrayList<>();
        path(root,l,sb);

        return l;
    }
}
