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
    int diameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
        
    }
    private int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=height(root.left);//left subtree ki height nikalni hai
        int right=height(root.right);//right subtree ki height niklani
        diameter=Math.max(diameter,left+right);////dono height k sum krke diameter update krna
        return 1+Math.max(left,right);
    }
}
