class Solution {
    public boolean isBalanced(TreeNode root) {

        return height(root) != -1;
    }

    public int height(TreeNode root) {

        // Empty node ki height 0 hoti hai
        if (root == null) {
            return 0;
        }

        // Left subtree ki height
        int left = height(root.left);

        // Agar left subtree unbalanced hai
        if (left == -1) {
            return -1;
        }

        // Right subtree ki height
        int right = height(root.right);

        // Agar right subtree unbalanced hai
        if (right == -1) {
            return -1;
        }

        // Height difference 1 se zyada nahi hona chahiye
        if (Math.abs(left - right) > 1) {
            return -1;
        }

        // Current node ki height return karo
        return Math.max(left, right) + 1;
    }
}