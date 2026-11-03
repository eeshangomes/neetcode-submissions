class Solution {
    public int removeElement(int[] nums, int val) {
        if(nums.length==0)
        return(0);
        if(nums.length==1 && nums[0]==val)
        return(0);
        if(nums.length==1 && nums[0]!=val)
        return(1);
        int j=nums.length-1;
        int i=j-1;
        int temp=0,count=0;
        while(i>=0)
        {
            if(nums[i]==val && nums[j]!=val)
            {
                temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i--;
                j--;
                count++;
                continue;
            }
            if(i==j && nums[i]==val)
            {
                count++;
                i--;
                j--;
                continue;
            }
            if(i==j)
            {
                i--;
                continue;
            }
            if(nums[i]==val && nums[j]==val)
            {
                j--;
                count++;
                continue;
            }
            else
            {
                i--;
            }
        }
        return(nums.length-count);
    }
}