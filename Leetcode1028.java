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
    int i=0;
    int n;
    TreeNode solve(String s,int depth){
        if(i>=n){
            return null;
        }
        ///step1. ham depth ko count karnge 

        
        int j=i;
        int d=0;
        while(j<n && s.charAt(j)=='-'){
            d++;
            j++;
        }

        /// ham depth check krange 
        if(d!=depth){
            return null;
        }

        // ham string num ko digit me badlenege 

        i=j;
        int num=0;
        while(i<n && Character.isDigit(s.charAt(i))){
            num=(num*10)+s.charAt(i)-'0';
            i++;
        }
        /// abbb aham us umber ki node banyge 
        TreeNode root=new TreeNode(num);

        root.left=solve(s,depth+1);
        root.right=solve(s,depth+1);
        return root;
    }

    public TreeNode recoverFromPreorder(String traversal) {
        i=0;
        n=traversal.length();
        String s=traversal;
        return solve(s,0);
    }
}
