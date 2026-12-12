class Solution {
    public long maxProduct(int[] nums) {
        long a=0,b=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            long ax=Math.abs(nums[i]);
            if(ax>a)
            {
                b=a;
                a=ax;
            }
            else if(ax>b)
            {
                b=ax;
            }
        }
        return a*b*100000;
    }
}