class MyHashMap {
    ArrayList<ArrayList<Integer>>ans;
    public MyHashMap() {
        ans=new ArrayList<>();
    }
    
    public void put(int key, int value) {
        for(int i=0;i<ans.size();i++)
        {
            if(ans.get(i).get(0)==key)
            {
                ans.get(i).set(1,value);
                return;
            }
        }
        ArrayList<Integer>sub=new ArrayList<>();
        sub.add(key);
        sub.add(value);
        ans.add(sub);
    }
    
    public int get(int key) {
        for(int i=0;i<ans.size();i++)
        {
            if(ans.get(i).get(0)==key)
            {
                return(ans.get(i).get(1));
            }
        }
        return(-1);
    }
    
    public void remove(int key) {
        for(int i=0;i<ans.size();i++)
        {
            if(ans.get(i).get(0)==key)
            {
                ans.remove(i);
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */