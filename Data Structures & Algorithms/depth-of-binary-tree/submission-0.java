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
    private int depth(TreeNode root, int depth){
        if(root == null){
            return depth;
        }
        int d1 = depth(root.left, depth + 1);
        int d2 = depth(root.right, depth + 1);
        return Math.max(d1, d2);
    }
    public int maxDepth(TreeNode root) {
        return depth(root, 0);
    }
}
