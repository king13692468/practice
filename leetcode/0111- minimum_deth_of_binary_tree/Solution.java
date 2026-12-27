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
    public int minDepth(TreeNode root) {
        // Empty tree
        if (root == null) {
            return 0;
        }

        // If there's only a right child, the shortest path must go right
        if (root.left == null) {
            return 1 + minDepth(root.right);
        }

        // If there's only a left child, the shortest path must go left
        if (root.right == null) {
            return 1 + minDepth(root.left);
        }

        // Both children exist — take the shorter side
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }
}
