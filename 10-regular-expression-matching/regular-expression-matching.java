class Solution {
    public boolean isMatch(String s, String p) {
        int idx1=s.length();
        int idx2=p.length();
        int dp[][]=new int[idx1][idx2];
        for(int i[]:dp)
        {
            Arrays.fill(i,-1);
        }
        return helper(s,idx1-1,p,idx2-1,dp);
    }
    public boolean helper(String s,int idx1,String p,int idx2,int dp[][])
    {
        if(idx1<0 && idx2<0)
        {
            return true;
        }
        if(idx1<0)
        {
            for(int i=0;i<=idx2;i=i+2)
            {
                if(i+1>idx2 || p.charAt(i+1)!='*')
                {
                    return false;
                }
            }
            return true;
        }
        if(idx2<0)
        {
            return false;
        }
        if(dp[idx1][idx2]!=-1)
        {
            return dp[idx1][idx2]==1;
        }
        boolean f=false;
        if(s.charAt(idx1)==p.charAt(idx2) || p.charAt(idx2)=='.')
        {
            boolean res=helper(s,idx1-1,p,idx2-1,dp);
            dp[idx1][idx2]=(res)?1:0;
            return res;
        }
        else if(p.charAt(idx2)=='*')
        {
            if(idx2==0)
            {
                f=false;
            }
            else
            {
                boolean zero=helper(s,idx1,p,idx2-2,dp);
                boolean take=false;
                if(p.charAt(idx2-1)==s.charAt(idx1) || p.charAt(idx2-1)=='.')
                {
                    take=helper(s,idx1-1,p,idx2,dp)||helper(s,idx1,p,idx2-2,dp);
                }
                f=zero||take;
            }
        }
        dp[idx1][idx2]=(f)?1:0;
        return f;
    }
}