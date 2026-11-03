class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        return(false);
        HashMap<Character, Integer> set=new HashMap<>();
        for(int i=0;i<s.length();i++)
        set.put(s.charAt(i),set.getOrDefault(s.charAt(i),0)+1);
        int x;
        for(int i=0;i<t.length();i++)
        {
            if(set.containsKey(t.charAt(i)))
            {
                x=set.get(t.charAt(i));
                if(x==0)
                return(false);
                else
                set.put(t.charAt(i),set.getOrDefault(t.charAt(i),0)-1);
            }
            else
            return(false);
        }
        return(true);
    }
}
