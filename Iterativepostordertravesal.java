/* Binary Tree Node Structure
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/
class Solution {
    ArrayList<Integer> postOrder(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();

                if(root == null) {
                    return ans;
                }

                Stack<Node> st1 = new Stack<>();
                Stack<Node> st2 = new Stack<>();

                st1.push(root);
                
                while(!st1.isEmpty()){
                    Node curr=st1.pop();
                    st2.push(curr);
                    
                    if(curr.left!=null){
                        st1.push(curr.left);
                    }
                    if(curr.right!=null){
                        st1.push(curr.right);
                    }
                }
                
                while(!st2.isEmpty()){
                     ans.add(st2.pop().data);
                }
                return ans;
    }
}
