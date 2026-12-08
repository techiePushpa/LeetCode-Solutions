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

    public TreeNode bstFromPreorder(int[] preorder) {

        int[] index = {0};

        return buildTree(preorder, index,
                         Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public TreeNode buildTree(int[] preorder, int[] index,
                              long min, long max) {

        // All elements have been used
        if (index[0] == preorder.length) {
            return null;
        }

        int value = preorder[index[0]];

        // Check whether the value belongs in this range
        if (value <= min || value >= max) {
            return null;
        }

        // Create the node
        TreeNode root = new TreeNode(value);

        // Move to the next element
        index[0]++;

        // Construct left subtree
        root.left = buildTree(preorder, index, min, value);

        // Construct right subtree
        root.right = buildTree(preorder, index, value, max);

        return root;
    }
}
