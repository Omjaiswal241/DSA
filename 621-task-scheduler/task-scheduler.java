class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->Integer.compare(b,a));
        int t=tasks.length;
        int freq[]=new int[26];
        int res=0;
        for(int i=0;i<t;i++)
        {
            freq[tasks[i]-'A']++;
        }
        for(int i=0;i<26;i++)
        {
            if(freq[i]!=0)
            {
                pq.add(freq[i]);
            }
        }
        while(pq.size()!=0)
        {
            List<Integer> li=new ArrayList<>();
            for(int i=1;i<=n+1;i++)
            {
                if(pq.size()!=0)
                {
                    int f=pq.poll();
                    f--;
                    li.add(f);
                }
            }
            for(int i=0;i<li.size();i++)
            {
                if(li.get(i)!=0)
                {
                    pq.add(li.get(i));
                }
            }
            if(pq.size()==0)
            {
                res+=li.size();
            }
            else
            {
                res+=n+1;
            }
        }
        return res;
    }
}