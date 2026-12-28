class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        boolean lighted[]=new boolean[n];
        for(int i=0;i<n;i++)
        {
            if(lights[i]!=0)
            {
                int j=lights[i];
                lighted[i]=true;
                i++;
                while(i<n && j>0)
                {
                    lighted[i]=true;
                    j--;
                    j=Math.max(lights[i],j);
                    if(j!=0)
                    {
                    i++;
                    }
                }
            }
        }
        for(int i=n-1;i>=0;i--)
        {
            if(lights[i]!=0)
            {
                int j=lights[i];
                lighted[i]=true;
                i--;
                while(i>=0 && j>0)
                {
                    lighted[i]=true;
                    j--;
                    j=Math.max(lights[i],j);
                    if(j!=0)
                    {
                    i--;
                    }
                }
            }
        }
        int cnt=0;
        for(int i=0;i<n;i++)
        {
            if(lighted[i]==false && i!=n-1)
            {
                lighted[i+1]=true;
                lighted[i]=true;
                if(i+2<n)
                {
                lighted[i+2]=true;
                }
                cnt++;
            }
            else if(lighted[i]==false && i==n-1)
            {
                cnt++;
            }
        }
        return cnt;
    }
}