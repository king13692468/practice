import java.util.ArrayList;
import java.util.List;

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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        traverse(root, result);
        return result;
    }

    // Helper method to do the actual recursion
    private void traverse(TreeNode node, List<Integer> result) {
        // Base case: if the node is null, we've hit a dead end
        if (node == null) {
            return;
        }

        // 1. Go all the way down the left side
        traverse(node.left, result);
        
        // 2. Process the current node (add it to the list)
        result.add(node.val);
        
        // 3. Go down the right side
        traverse(node.right, result);
    }
}
