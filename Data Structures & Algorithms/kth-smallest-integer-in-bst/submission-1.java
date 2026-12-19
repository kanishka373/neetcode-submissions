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
class Solution{
    int count=0;//it tells how many nodes you visted
    int ans=0;//kth smallest element ko store krega y
    public int kthSmallest(TreeNode root,int k){
        inorder(root,k);
        return ans;
    }
    private  void inorder(TreeNode root,int k){
        if(root==null){
            return;
        }
        inorder(root.left,k);//left subtree visit hoga acc to inorder rule
        count++;//curr node visit kri toh count inc hoga
        if(count==k){
            ans=root.val;//ans store hoga isme
            return;
        }
        inorder(root.right,k);//last m right hoga...becz bhi end nhi krkste hm
    }
}