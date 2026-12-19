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
    public void sz(TreeNode root,StringBuilder S){
        if(root==null){
            S.append("null,");
            return ;
        }
        S.append(root.val).append(",");
        sz(root.left,S);
        sz(root.right,S);
    }
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder S=new StringBuilder();
        sz(root,S);
        return S.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
         Queue<String> q = new LinkedList<>(
            Arrays.asList(data.split(","))
        );

        return buildTree(q);
    }

    public TreeNode buildTree(Queue<String> q) {

        String val = q.poll();

        if(val.equals("null")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(val));

        root.left = buildTree(q);
        root.right = buildTree(q);

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
