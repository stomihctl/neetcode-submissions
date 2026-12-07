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
    private int max = 0;
    private int longest(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftsize = longest(root.left);
        int rightsize = longest(root.right);
        max = Math.max(max, leftsize + rightsize);
        return Math.max(leftsize, rightsize) + 1;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        longest(root);
        return max;
    }
}
