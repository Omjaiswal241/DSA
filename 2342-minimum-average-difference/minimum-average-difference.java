class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long pre[]=new long[n];
        long  suff[]=new long[n];
        pre[0]=nums[0];
        for(int i=1;i<n;i++)
        {
            pre[i]=nums[i]+pre[i-1];
        }
        suff[n-1]=0;
        for(int i=n-2;i>=0;i--)
        {
            suff[i]=nums[i+1]+suff[i+1];
        }
        long res=Long.MAX_VALUE;
        int res_idx=-1;
        for(int i=0;i<n;i++)
        {
            long sec=(i==n-1)?0:suff[i]/(n-i-1);
            long abs_diff=Math.abs(pre[i]/(i+1)-sec);
            if(res>abs_diff)
            {
                res=abs_diff;
                res_idx=i;
            }
        }
        return res_idx;
    }
}