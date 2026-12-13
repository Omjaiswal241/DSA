class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char x=s.charAt(i);
            if(Character.isLetter(x))
            {
                sb.append(x);
            }
            else
            {
                char ch=(char)((int)sb.charAt(sb.length()-1)+Integer.parseInt(x+""));
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}