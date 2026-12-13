class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        shifts[n-1]=shifts[n-1]%26;
        for(int i=n-2;i>=0;i--)
        {
            shifts[i]=(shifts[i]+shifts[i+1])%26;
        }
        for(int i=0;i<n;i++)
        {
            char x=s.charAt(i);
            int val=((int)x+shifts[i]);
            val=(val>122)?(val-122)+96:val;
            sb.append((char)(val));
        }
        return sb.toString();
    }
}