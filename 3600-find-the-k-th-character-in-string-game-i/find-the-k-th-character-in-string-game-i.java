class Solution {
    public char kthCharacter(int k) {
        StringBuilder sb=new StringBuilder();
        sb.append('a');
        while(sb.length()<=k)
        {
            StringBuilder attached=new StringBuilder();
            for(int i=0;i<sb.length();i++)
            {
                int val=(int)(sb.charAt(i));
                char next=(val==122)?'z':(char)(val+1);
                attached.append(next);
            }
            sb.append(attached);
        }
        return sb.charAt(k-1);
    }
}