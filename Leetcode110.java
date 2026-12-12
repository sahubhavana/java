/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
    int balcheck(TreeNode* root){
      if(root==nullptr){
        return 0;
      }
      int x=balcheck(root->left);
      int y=balcheck(root->right);
      int sum=abs(x-y);
      if(x==-1|| y==-1){
             return -1;
      }
      if(sum>1){
        return -1;
      }
      return 1+max(x,y);
    }
public:
    bool isBalanced(TreeNode* root) {
       return balcheck(root) != -1;
    }
};
