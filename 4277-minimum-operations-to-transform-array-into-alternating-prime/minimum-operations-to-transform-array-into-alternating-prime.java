class Solution {
    int n=100004;
    boolean ar[];
    public int minOperations(int[] nums) {
        ar=new boolean[n];
        ar[0]=true;
        ar[1]=true;
        for(int i=2;i<=316;i++)
        {
            if(ar[i]==false)
            {
                for(int j=i*i;j<n;j=j+i)
                {
                    ar[j]=true;
                }
            }
        }
        int res=0;
        for(int i=0;i<nums.length;i++)
        {
            int j=nums[i];
            if((i&1)==1)
            {
                while(ar[j]==false)
                {
                    res++;
                    j++;
                }
            }
            else
            {
                while(ar[j]==true)
                {
                    res++;
                    j++;
                }
            }
        }
        return res;
    }
}