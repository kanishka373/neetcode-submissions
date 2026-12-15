class Solution{
    public int rob(int[]nums){
        if(nums.length==1){
            return nums[0];
        }
        int case1=robRange(nums,0,nums.length-2);//last include nhi hoga
        int case2=robRange(nums,1,nums.length-1);//first include nhi hoga isme
        return Math.max(case1,case2);//dono s jo max hoga bo return hoga
    }
    public int robRange(int[] nums,int start,int end){
        int prev2=0;
        int prev1=0;
        for(int i=start;i<=end;i++){
            int curr=Math.max(prev1,prev2+nums[i]);//same logic as house rober part 1
            prev2=prev1;//update hoga max money
            prev1=curr;

        }
        return prev1;
    }
}