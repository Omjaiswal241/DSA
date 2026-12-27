class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<t.length();i++)
        {
            char x=t.charAt(i);
            hm.put(x,hm.getOrDefault(x,0)+1);
        }
        int i=0,j=0;
        int n=s.length();
        int cnt=t.length();
        int min_idx=-1;
        int min=Integer.MAX_VALUE;
        while(i<n)
        {
            char x=s.charAt(i);
            if(hm.containsKey(x) && hm.get(x)>0)
            {
                cnt--;
                hm.put(x,hm.get(x)-1);
            }
            else
            {
                hm.put(x,hm.getOrDefault(x,0)-1);
            }
            while(j<=i && cnt==0)
            {
                if(min>(i-j+1))
                {
                    min=i-j+1;
                    min_idx=j;
                }
                char ch=s.charAt(j);
                hm.put(ch,hm.get(ch)+1);
                j++;
                if(hm.get(ch)>0)
                {
                    cnt++;
                }
            }
            i++;
        }
        return (min_idx==-1)?"":s.substring(min_idx,min_idx+min);
    }
}