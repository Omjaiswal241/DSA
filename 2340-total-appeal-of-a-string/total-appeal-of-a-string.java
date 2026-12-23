class Solution {
    public long appealSum(String s) {
        int last[]=new int[26];
        Arrays.fill(last,-1);
        int n=s.length();
        long res=0;
        for(int i=0;i<n;i++)
        {
            char x=s.charAt(i);
            res+=(long)(i-last[x-'a'])*(n-i);
            last[x-'a']=i;
        }
        return res;
    }
}