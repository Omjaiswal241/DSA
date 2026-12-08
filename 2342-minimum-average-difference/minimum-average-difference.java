class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long res=Long.MAX_VALUE;
        int res_idx=-1;
        long sum=0;
        long tot_sum=0;
        for(int i=0;i<n;i++)
        {
            tot_sum+=nums[i];
        }
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
            long pre=sum/(i+1);
            long suff=(i==n-1)?0:(tot_sum-sum)/(n-i-1);
            long diff=Math.abs(pre-suff);
            if(res>diff)
            {
                res=diff;
                res_idx=i;
            }
        }
        return res_idx;
    }
}