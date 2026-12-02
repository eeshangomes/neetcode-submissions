class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack=new Stack<>();
        int temp1=0,temp2=0,sum=0;
        for(int i=0;i<operations.length;i++)
        {
            if(operations[i].equals("C"))
            {
                stack.pop();
                continue;
            }
            else if(operations[i].equals("D"))
            {
                stack.push((stack.peek())*2);
                continue;
            }
            else if(operations[i].equals("+"))
            {
                temp1=stack.pop();
                temp2=stack.peek()+temp1;
                stack.push(temp1);
                stack.push(temp2);
                continue;
            }
            else
            {
                stack.push(Integer.parseInt(operations[i]));
                continue;
            }
        }
        while(!stack.isEmpty())
        {
            sum+=stack.pop();
        }
        return(sum);
    }
}