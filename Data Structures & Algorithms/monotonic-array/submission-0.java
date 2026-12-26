class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean increase=true;
        boolean decrease=true;
        for(int i=0;i<nums.length-1;i++){//hr element compare hoga
            if(nums[i]>nums[i+1]){//agr curr el next se bda h toh inc order break hoga
                increase=false;
            }
            if(nums[i]<nums[i+1]){//agr curr el next se small h toh dec order break hoga
                decrease=false;
            }
        }
        return increase || decrease;//if inc or dec s koi bhi ek possible h toh true return kro
        
    }
}