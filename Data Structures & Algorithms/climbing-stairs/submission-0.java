class Solution {
    public int climbStairs(int n) {
        if(n<=2){
            return n;
        }
        int prev2=1;//1 stair reach krne k liy 1 way
        int prev1=2;//2 stair reach krne k liy 2 way
        for(int i=3;i<=n;i++){//3rd stair k liy calc 
            int curr=prev2+prev1;//current stair k total ways
            //values update hongi
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
        
    }
}
