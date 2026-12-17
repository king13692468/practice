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
    public boolean isSymmetric(TreeNode root) {
        // An empty tree is symmetric by definition
        if (root == null) {
            return true;
        }
        // Check if the left subtree is a mirror of the right subtree
        return isMirror(root.left, root.right);
    }

    // Helper to compare two subtrees as mirror images
    private boolean isMirror(TreeNode left, TreeNode right) {
        // Both empty — they match
        if (left == null && right == null) {
            return true;
        }

        // One empty, one not — mismatch
        if (left == null || right == null) {
            return false;
        }

        // Values must be equal
        if (left.val != right.val) {
            return false;
        }

        // Now the key twist: compare crossed over
        // left's left should mirror right's right
        // left's right should mirror right's left
        return isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }
}
