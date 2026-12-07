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
    private int balanced(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftsize = balanced(root.left);
        int rightsize = balanced(root.right);

        if(leftsize != -1 && rightsize != -1 && Math.abs(leftsize - rightsize) <= 1){
            return Math.max(leftsize, rightsize) + 1;
        }
        else{
            return -1;
        }
    }
    public boolean isBalanced(TreeNode root) {
        return balanced(root) != -1;
    }
}
