class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums.length==1) return nums;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer>[] freq=new ArrayList[nums.length+1];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) 
        {
            int num = entry.getKey();
            int frequency = entry.getValue();
            if (freq[frequency] == null) 
            {
                freq[frequency] = new ArrayList<>();
            }
            freq[frequency].add(num);
        }
        int ans[] = new int[k];
        int index = 0;
        for (int i = freq.length - 1; i >= 1; i--) {
            
            if (freq[i] != null) {
                for (int num : freq[i]) {
                    ans[index] = num;
                    index++;

                    if (index == k) {
                        return ans;
                    }
                }
            }
        }
        return(ans);
    }
}
