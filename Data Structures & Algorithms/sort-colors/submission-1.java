class Solution {
    public void sortColors(int[] nums) {
        int left=0, right=(nums.length)-1,temp=0,i=0;
        while(i<=right)
        {
            if(nums[i]==0)
            {
                temp=nums[left];
                nums[left]=nums[i];
                nums[i]=temp;
                left++;
                i++;
                continue;
            }
            else if(nums[i]==2)
            {
                temp=nums[right];
                nums[right]=nums[i];
                nums[i]=temp;
                right--;
                continue;
            }
            else
            {
                i++;
                continue;
            }
        }
    }
}