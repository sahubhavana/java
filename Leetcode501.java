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
    void fmode(TreeNode root,ArrayList<Integer>l){
            if(root==null){
                return;
            }
            l.add(root.val);
            fmode(root.left,l);
            fmode(root.right,l);
    }
    public int[] findMode(TreeNode root) {
        if(root==null){
            return new int[0];
        }
        ArrayList<Integer>l=new ArrayList<>();

        fmode(root,l);

        HashMap<Integer, Integer> map = new HashMap<>();

        int max = 0;

        for(int x : l) {
            map.put(x, map.getOrDefault(x, 0) + 1);
            max = Math.max(max, map.get(x));
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for(int x : map.keySet()) {
            if(map.get(x) == max) {
                ans.add(x);
            }
        }

        int[] a = new int[ans.size()];

        for(int i = 0; i < ans.size(); i++) {
            a[i] = ans.get(i);
        }

        return a;
    }
}
