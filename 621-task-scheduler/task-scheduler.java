class Solution {
    public int leastInterval(char[] tasks, int n) {
        int m=tasks.length;
        int ar[]=new int[26];
        for(int i=0;i<m;i++)
        {
            ar[tasks[i]-'A']++;
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int i=0;i<26;i++)
        {
            if(ar[i]!=0)
            {
                pq.add(ar[i]);
            }
        }
        int res=0;
        while(pq.size()!=0)
        {
            List<Integer> li=new ArrayList<>();
            for(int i=1;i<=n+1;i++)
            {
                if(pq.size()!=0)
                {
                li.add(pq.poll()-1);
                }
                else
                {
                    break;
                }
            }
            for(int i=0;i<li.size();i++)
            {
                if(li.get(i)!=0)
                {
                    pq.add(li.get(i));
                }
            }
            if(pq.size()!=0)
            {
                res+=n+1;
            }
            else
            {
                res+=li.size();
            }
        }
        return res;
    }
}