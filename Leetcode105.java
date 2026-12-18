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

    int preidx = 0;

    int search(int[] inorder, int left, int right, int value) {
        for(int i = left; i <= right; i++) {
            if(inorder[i] == value) {
                return i;
            }
        }
        return -1;
    }

    TreeNode buildtree(int[] preorder, int[] inorder, int left, int right) {

        if(left > right) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preidx]);

        int index = search(inorder, left, right, preorder[preidx]);

        preidx++;

        root.left = buildtree(preorder, inorder, left, index - 1);

        root.right = buildtree(preorder, inorder, index + 1, right);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        preidx = 0;

        return buildtree(preorder, inorder, 0, inorder.length - 1);
    }
}

