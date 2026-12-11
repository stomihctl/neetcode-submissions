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
    private boolean sameTree(TreeNode root1, TreeNode root2){
        if(root1 == null || root2 == null){
            return root1 == null && root2 == null;
        }
        boolean retLeft = sameTree(root1.left, root2.left);
        boolean retRight = sameTree(root1.right, root2.right);
        return retLeft && retRight && root1.val == root2.val;
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return sameTree(p, q);
    }
}
