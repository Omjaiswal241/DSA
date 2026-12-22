class Solution {
    public int minDeletion(String s, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int ar[]=new int[26];
        for(int i=0;i<s.length();i++)
        {
            char x=s.charAt(i);
            ar[x-97]++;
        }
        for(int i=0;i<26;i++)
        {
            if(ar[i]!=0)
            {
                pq.add(ar[i]);
            }
        }
        int res=0;
        while(pq.size()>k)
        {
            res+=pq.poll();
        }
        return res;
    }
}