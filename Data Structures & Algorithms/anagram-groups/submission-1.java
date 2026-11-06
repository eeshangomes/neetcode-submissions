class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
            char[] chars=strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted=new String(chars);
            if(map.containsKey(sorted))
            {
                map.get(sorted).add(strs[i]);
                continue;
            }
            List<String> arr=new ArrayList<>();
            arr.add(strs[i]);
            map.put(sorted,arr);
        }
        List<List<String>> ans=new ArrayList<>();
        for(Map.Entry<String, List<String>> entry: map.entrySet())
        {
            ans.add(entry.getValue());
        }
        return(ans);
    }
}