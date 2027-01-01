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
    public boolean findTarget(TreeNode root, int k) {
        Stack<TreeNode>leftStack = new Stack<>();
        Stack<TreeNode>rightStack = new Stack<>();

        leftPush(root,leftStack);
        rightPush(root,rightStack);

        TreeNode left = nextSmallest(leftStack);
        TreeNode right = nextLargest(rightStack);

        while(left != null && right != null && left.val < right.val){
            int sum = left.val + right.val;

            if(sum == k){
                return true;
            }else if(sum < k){
                left = nextSmallest(leftStack);
            }else{
                right = nextLargest(rightStack);
            }
        }
        return false;

    }

    public void leftPush(TreeNode node,Stack<TreeNode>stack){

        while(node != null){
            stack.push(node);
            node = node.left;
        }
    }

    public void rightPush(TreeNode node,Stack<TreeNode>stack){

        while(node != null){
            stack.push(node);
            node = node.right;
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

    public TreeNode nextLargest(Stack<TreeNode>stack){
        if(stack.isEmpty()){
            return null;
        }

        TreeNode node = stack.pop();
        rightPush(node.left,stack);
        return node;
    }
}