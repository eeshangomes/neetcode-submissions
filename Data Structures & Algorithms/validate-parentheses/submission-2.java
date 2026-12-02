class Solution {
    public boolean isValid(String s) {
        if(s.length()%2==1) return(false);
        boolean ans=true;
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='[')
            {
                stack.push(s.charAt(i));
            }
            else
            {
                if(stack.isEmpty())
                {
                    ans=false;
                    break;
                }
                if((s.charAt(i)==')' && stack.peek()=='(') || (s.charAt(i)=='}' && stack.peek()=='{') || (s.charAt(i)==']' && stack.peek()=='['))
                {
                    stack.pop();
                }
                else
                {
                    ans=false;
                    break;
                }
            }
        }
        if(!stack.isEmpty())
        ans=false;
        return(ans);
    }
}
