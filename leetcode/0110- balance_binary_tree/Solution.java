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
    public boolean isBalanced(TreeNode root) {
        // If the helper returns -1, some subtree was unbalanced
        return checkHeight(root) != -1;
    }

    // Returns the height of the subtree, or -1 if it's unbalanced
    private int checkHeight(TreeNode node) {
        // Empty tree has height 0 and is balanced
        if (node == null) {
            return 0;
        }

        // Check the left subtree
        int leftHeight = checkHeight(node.left);
        if (leftHeight == -1) {
            return -1; // Left side already unbalanced, bail out early
        }

        // Check the right subtree
        int rightHeight = checkHeight(node.right);
        if (rightHeight == -1) {
            return -1; // Right side already unbalanced, bail out early
        }

        // If the two sides differ by more than 1, this node is unbalanced
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // Otherwise, return this node's height
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
