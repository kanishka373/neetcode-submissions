class Solution{
    public List<Integer> postorderTraversal(TreeNode root){
        List<Integer> ans=new ArrayList<>();
        solve(root,ans);
        return ans;
    }

    public void solve(TreeNode root,List<Integer> ans){
        if(root==null){//agr root h exist nhi krta toh kuch return nhi hoga
            return;
        }
        solve(root.left,ans);//phele first subtree traverse krnege
        solve(root.right,ans);//phir right subtree traverse krenge
        ans.add(root.val);//last me root krenge acc to property
    }
}