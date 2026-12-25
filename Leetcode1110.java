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
    ArrayList<TreeNode>L=new ArrayList<>();
    TreeNode DN(TreeNode root,int[] to_delete){
        if(root==null){
            return null;
        }


        root.left = DN(root.left, to_delete);
        root.right = DN(root.right, to_delete);
        boolean delete=false;
        for(int i=0;i<to_delete.length;i++){
            if(to_delete[i]==root.val){
                delete=true;
                break;
            }
        }
        if(delete){
               

                /// 2.that node have either left ya right child 

                if(root.left!=null){
                    L.add(root.left);
                }  
                if(root.right!=null){
                    L.add(root.right);
                }
                return null;

            }

        return root;
        }
    
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
     DN(root,to_delete);
     if(root != null && !contains(to_delete, root.val)) {
            L.add(root);
        }

        return L;
    
    }
    boolean contains(int[] arr,int val) {
        for(int x : arr) {
            if(x == val) return true;
        }
        return false;
    }
    
}
