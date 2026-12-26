class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int res=0;
        for(int i:nums)
        {
            res+=cnt(i,digit);
        }
        return res;
    }
    public int cnt(int n,int digit)
    {
        int ans=0;
        while(n>0)
        {
            int d=n%10;
            if(d==digit)
            {
                ans++;
            }
            n=n/10;
        }
        return ans;
    }
}