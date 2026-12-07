class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        boolean flag[]=new boolean[n];
        boolean placed[]=new boolean[n];
        for(int i=1;i<n-1;i++)
        {
            if(hamsters.charAt(i-1)=='H' && hamsters.charAt(i+1)=='H' && placed[i-1]==false && placed[i+1]==false &&  hamsters.charAt(i)=='.')
            {
                placed[i-1]=true;
                placed[i+1]=true;
                flag[i]=true;
            }
        }
        for(int i=0;i<n;i++)
        {
            if(hamsters.charAt(i)=='H' && placed[i]==false)
            {
                if(i==0 && n>1)
                {
                    if(hamsters.charAt(1)=='.')
                    {
                        placed[0]=true;
                        flag[1]=true;
                    }
                }
                else if(i==n-1 && n>1)
                {
                    if(hamsters.charAt(n-2)=='.')
                    {
                        placed[n-1]=true;
                        flag[n-2]=true;
                    }
                }
                else if(n>1)
                {
                    if(flag[i-1]==false && hamsters.charAt(i-1)!='H')
                    {
                        flag[i-1]=true;
                        placed[i]=true;
                    }
                    else if(flag[i+1]==false && hamsters.charAt(i+1)!='H')
                    {
                        flag[i+1]=true;
                        placed[i]=true;
                    }
                }
            }
        }
        int cnt=0;
        for(int i=0;i<n;i++)
        {
            if(hamsters.charAt(i)=='H' && placed[i]==false)
            {
                return -1;
            }
            else if(flag[i]==true)
            {
                cnt++;
            }
        }
        return cnt;
    }
}