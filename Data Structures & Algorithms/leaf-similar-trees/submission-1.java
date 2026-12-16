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
    public boolean leafSimilar(TreeNode root1,TreeNode root2){
        List<Integer> list1=new ArrayList<>();
        List<Integer> list2=new ArrayList<>();
        findleaves(root1,list1);
        findleaves(root2,list2);
        return list1.equals(list2);
    }
    public void findleaves(TreeNode root,List<Integer> list){
        //base case
        if(root==null){//agr root h exist nhi krta toh kuch return n hoga 
            return;
        }
        if(root.left==null && root.right==null){//agr dono h null h toh curr node h left hai
            list.add(root.val);
        }
        findleaves(root.left,list);//otherwise left se traverse krke add krna h
        findleaves(root.right,list);//vice versa
    }
}