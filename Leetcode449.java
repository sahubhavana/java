/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    StringBuilder sb=new StringBuilder();
    int i=0;
    String[] arr;
    void sz(TreeNode root){
        if(root==null){
            sb.append("null,");
            return;
        }
        sb.append(root.val).append(",");
        sz(root.left);
        sz(root.right);
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        sz(root);
        return sb.toString();
    }
    TreeNode dz( ){
        if(arr[i].equals("null")){
            i++;
            return null;
        }
        int num = Integer.parseInt(arr[i]);
        i++;
        TreeNode root=new TreeNode(num);
        root.left=dz();
        root.right=dz();
        return root;
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        arr=data.split(",");
        i=0;
        return dz();
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;
