class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans=strs[0];
        int i=0;
        while(i<strs.length)
        {
            if(strs[i].startsWith(ans))
            {
                i++;
            }
            else
            {
                if(ans.length()==1)
                return("");
                else
                ans=ans.substring(0,ans.length()-1);
            }
        }
        return(ans);
    }
}