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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Case 1: Both trees are empty at this spot — they match
        if (p == null && q == null) {
            return true;
        }

        // Case 2: One is empty and the other has a node — mismatch
        if (p == null || q == null) {
            return false;
        }

        // Case 3: Both have nodes, but different values — mismatch
        if (p.val != q.val) {
            return false;
        }

        // Case 4: Current nodes match. Now check left and right subtrees.
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
