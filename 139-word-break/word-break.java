class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int dp[]=new int[s.length()];
        Arrays.fill(dp,-1);
        HashSet<String> hs=new HashSet<>();
        for(String str:wordDict)
        {
            hs.add(str);
        }
        return helper(s,hs,dp,0);
    }
    public boolean helper(String s,HashSet<String> hs,int dp[],int idx)
    {
        if(idx==s.length())
        {
            return true;
        }
        if(dp[idx]!=-1)
        {
            return dp[idx]==1;
        }
        for(int i=idx+1;i<=s.length();i++)
        {
            if(hs.contains(s.substring(idx,i)))
            {
                boolean res=helper(s,hs,dp,i);
                dp[idx]=(res)?1:0;
                if(res)
                {
                    return res;
                }
            }
        }
        return false;
    }
}