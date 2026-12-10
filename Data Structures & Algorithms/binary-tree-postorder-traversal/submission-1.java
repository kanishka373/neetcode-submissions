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
    public List<Integer> postorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList<>();

        solve(root, ans);

        return ans;
    }

    void solve(TreeNode root, List<Integer> ans) {

        if (root == null) {
            return;
        }

        // Step 1: Left subtree
        solve(root.left, ans);
        // Step 2: Right subtree
        solve(root.right, ans);
        // Step 3: Root
        ans.add(root.val);
    }
}
