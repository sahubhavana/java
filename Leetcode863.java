/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    //step1.sab se pahle ham har node ka parent ko with left or right ke saath store karnge matlab(node->parent kon hai)
    HashMap<TreeNode, TreeNode> parent = new HashMap<>();
    void markparent(TreeNode root){
        if(root==null){
            return;
        }
        if(root.left!=null){
            parent.put(root.left,root);
            markparent(root.left);
        }
        if(root.right!=null){
            parent.put(root.right,root);
            markparent(root.right);
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        markparent(root);
        Queue<TreeNode> q = new LinkedList<>();
        HashSet<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        while(!q.isEmpty()){
            int size=q.size();
            if(k==0){
                break;
            }

            for(int i=0;i<size;i++){

                TreeNode node=q.poll();

                ///abb ham left ko q me put karnge

                if(node.left!=null  && !visited.contains(node.left)){
                    q.offer(node.left);
                    visited.add(node.left);
                }

                /// ab ham right child ko dalnge 
                
                if(node.right!=null  && !visited.contains(node.right)){
                    q.offer(node.right);
                    visited.add(node.right);
                }


                /// ab ham uske parent node ko dalnge 
               

                TreeNode p = parent.get(node);

                if (p != null && !visited.contains(p)) {
                    q.add(p);
                    visited.add(p);
                }


            }
            k--;
        }

        /// k level ke element ko list me store kar lenege 
        List<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {
            ans.add(q.poll().val);
        }

        return ans;

    }
}
