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
    public int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode>stack = new Stack<>();
        leftPush(root,stack);

        TreeNode left = nextSmallest(stack);

        while(k > 1){
            left = nextSmallest(stack);
            k--;
        }
        return left.val;
    }
    public void leftPush(TreeNode node , Stack<TreeNode>stack){
        while(node != null){
            stack.push(node);
            node = node.left;
        }
    }

    public TreeNode nextSmallest(Stack<TreeNode>stack){
        if(stack.isEmpty()){
            return null;
        }
        TreeNode node = stack.pop();
        leftPush(node.right,stack);
        return node;
    }
}