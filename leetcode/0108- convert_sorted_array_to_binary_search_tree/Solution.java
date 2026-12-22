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
    public TreeNode sortedArrayToBST(int[] nums) {
        // Kick off the recursion on the whole array
        return build(nums, 0, nums.length - 1);
    }

    // Helper that builds a balanced BST from nums[left...right]
    private TreeNode build(int[] nums, int left, int right) {
        // Base case: no numbers left in this range
        if (left > right) {
            return null;
        }

        // Pick the middle element — this keeps the tree balanced
        int mid = left + (right - left) / 2;
        TreeNode node = new TreeNode(nums[mid]);

        // Build the left and right subtrees from the remaining halves
        node.left = build(nums, left, mid - 1);
        node.right = build(nums, mid + 1, right);

        return node;
    }
}
