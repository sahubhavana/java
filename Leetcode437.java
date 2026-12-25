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
    void solve(TreeNode root,long sum,int targetSum, HashMap<Long, Integer> map){
        if(root==null){
            return;
        }
        /// 1.current node ka val sum add karange
        sum=sum+root.val;

        ///2. abb ham check karngr targetsum present hai ya nahi matalab (ki current sum me target ko minus karne par minus kiya hua sum already present hai ya  nahi map me)

        count+=map.getOrDefault((sum - targetSum), 0);

        ///3. abb current sum already hai to uski count ko bada do 

        map.put(sum, map.getOrDefault(sum, 0) + 1);

        ///4. abb left or right me move karnge 

        solve(root.left,sum,targetSum,map);
        solve(root.right,sum,targetSum,map);


        ///5.bapas jane par current sum ki entry delete karo map se 

        ///backtrack

         map.put(sum, map.get(sum) - 1);
    }
    public int pathSum(TreeNode root, int targetSum) {
        count = 0;

        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        solve(root, 0, targetSum, map);

        return count;
    }
}
