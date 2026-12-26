class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int ar[]=new int[101];
        for(int i:bulbs)
        {
            if(ar[i]==0)
            {
                ar[i]=1;
            }
            else
            {
                ar[i]=0;
            }
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<101;i++)
        {
            if(ar[i]==1)
            {
                res.add(i);
            }
        }
        return res;
    }
}