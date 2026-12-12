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
    bool sumcheck(TreeNode*root,int targetSum){
        if(root==nullptr){
            return false;
        }
        if(root->left==nullptr && root->right==nullptr){
            if (targetSum==root->val){
                return true;
            }
            else{
                return false;
            }
        }
        targetSum=targetSum-root->val;
        return sumcheck(root->left,targetSum)|| sumcheck(root->right,targetSum);
    }
public:
    bool hasPathSum(TreeNode* root, int targetSum) {
        if(root==nullptr){
            return false;
        }
        return sumcheck(root,targetSum);
    }
};
