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
    public int maxDepth(TreeNode root) {
        // Base case: an empty tree has depth 0
        if (root == null) {
            return 0;
        }

        // Ask the left and right subtrees how deep they are
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        // My depth is 1 (for myself) + whichever side is deeper
        return 1 + Math.max(leftDepth, rightDepth);
    }
}
