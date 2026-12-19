class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++)
        {
            sb.append(words[i]);
            if(s.contentEquals(sb))
            {
                return true;
            }
        }
        return false;
    }
}