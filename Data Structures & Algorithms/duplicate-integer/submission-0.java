class Solution {
    public boolean hasDuplicate(int[] nums) {
        if(nums.length==0 || nums.length==1)
        return(false);
        int j,i=0;
        for(i=0;i<nums.length;i++)
        {
            for(j=i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                return(true);
            }
        }
        return(false);
    }
}