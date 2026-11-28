
/**
 * Definition for a binary tree node.
 * class TreeNode {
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
    public TreeNode invertTree(TreeNode root) {

        // Agar node hi nahi hai, toh return null
        if (root == null) {
            return null;
        }

        // Left aur right child ko swap karo
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Left subtree ko invert karo
        invertTree(root.left);

        // Right subtree ko invert karo
        invertTree(root.right);

        // Inverted tree return karo
        return root;
    }
}
