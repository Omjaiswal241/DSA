class Solution {
    int MAXWIDTH;
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res=new ArrayList<>();
        MAXWIDTH=maxWidth;
        int i=0;
        int n=words.length;
        while(i<n)
        {
            int length=words[i].length();
            int gap=0;
            int j=i+1;
            while(j<n && length+gap+1+words[j].length()<=maxWidth)
            {
                length+=words[j].length();
                gap++;
                j++;
            }
            int remaining=maxWidth-length;
            int space=(gap==0)?0:remaining/gap;
            int extragap=(gap==0)?0:remaining%gap;
            if(j==n)
            {
                space=1;
                extragap=0;
            }
            res.add(solve(words,i,j,extragap,space));
            i=j;
        }
        return res;
    }
    public String solve(String[] words,int i,int j,int extragap,int space)
    {
        StringBuilder sb=new StringBuilder();
        for(int f=i;f<j;f++)
        {
            sb.append(words[f]);
            int k=0;
            if(f==j-1)
            {
                continue;
            }
            while(k<space)
            {
                sb.append(' ');
                k++;
            }
            if(extragap>0)
            {
                sb.append(' ');
                extragap--;
            }
        }
        while(sb.length()<MAXWIDTH)
        {
            sb.append(' ');
        }
        return sb.toString();
    }
}