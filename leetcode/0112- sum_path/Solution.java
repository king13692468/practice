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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        // Empty tree — no path exists
        if (root == null) {
            return false;
        }

        // Subtract this node's value from what we still need
        targetSum -= root.val;

        // If this is a leaf, check if we've hit exactly 0 remaining
        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        // Otherwise, try either the left or the right subtree
        return hasPathSum(root.left, targetSum) || hasPathSum(root.right, targetSum);
    }
}
