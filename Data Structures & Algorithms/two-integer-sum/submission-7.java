class Solution {
    public int[] twoSum(int[] nums, int target) {
        int ans[]=new int[2];
        ans[0]=0;
        ans[1]=1;
        if((ans[0]+ans[1])==target) return(ans);
        HashMap<Integer, Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],i);
        }
        int diff;
        for(int i=0;i<nums.length;i++)
        {
            diff=target-nums[i];
            if(map.containsKey(diff) && i!=(map.get(diff)))
            {
                int temp=map.get(diff);
                ans[0]=i;
                ans[1]=temp;
                break;
            }
        }
        return(ans);
    }
}
