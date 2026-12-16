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
    int nodesumlist(TreeNode root,ArrayList<Integer>l){
        if(root==null){
            return 0;
        }
        int left=nodesumlist(root.left,l);
        int right=nodesumlist(root.right,l);
        l.add(left+right+root.val);
        return left+right+root.val;
    }
    public int[] findFrequentTreeSum(TreeNode root) {
        ArrayList<Integer>l=new ArrayList<>();
        nodesumlist(root,l);
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxfreq = 0;
        for(int sum:l){
            int freq = map.getOrDefault(sum, 0) + 1;

            map.put(sum, freq);

            maxfreq = Math.max(maxfreq, freq);
        }
        ArrayList<Integer>ans=new ArrayList<>();
        for(int x:map.keySet()){
            if(map.get(x)==maxfreq){
                ans.add(x);
            }
        }
        int s=ans.size();
        int[]a=new int[s];
        for(int i=0;i<s;i++){
            a[i]=ans.get(i);
        }
        return a;
    }
}
