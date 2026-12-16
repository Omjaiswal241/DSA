class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<List<Integer>> li=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(land[i][j]==1)
                {
                    li.add(new ArrayList<>());
                    li.get(li.size()-1).add(i);
                    li.get(li.size()-1).add(j);
                    bfs(land,i,j,n,m,li,new boolean[n][m]);
                }
            }
        }
        int res[][]=new int[li.size()][4];
        for(int i=0;i<li.size();i++)
        {
            res[i][0]=li.get(i).get(0);
            res[i][1]=li.get(i).get(1);
            res[i][2]=li.get(i).get(2);
            res[i][3]=li.get(i).get(3);
        }
        return res;
    }
    public void bfs(int land[][],int i,int j,int n,int m,List<List<Integer>> li,boolean visited[][])
    {
        int directions[][]={{0,1},{1,0}};
        Queue<int[]> qu=new ArrayDeque<>();
        qu.add(new int[]{i,j});
        visited[i][j]=true;
        land[i][j]=0;
        int prev[]=new int[]{0,0};
        while(qu.size()!=0)
        {
            int size=qu.size();
            while(size-->0)
            {
                int curr[]=qu.poll();
                prev=curr;
                int r=curr[0];
                int c=curr[1];
                for(int dir[]:directions)
                {
                    int nr=dir[0]+r;
                    int nc=dir[1]+c;
                    if(nr<0 || nc<0 || nr>=n || nc>=m || visited[nr][nc] || land[nr][nc]==0)
                    {
                        continue;
                    }
                    visited[nr][nc]=true;
                    land[nr][nc]=0;
                    qu.add(new int[]{nr,nc});
                }
            }
        }
        li.get(li.size()-1).add(prev[0]);
        li.get(li.size()-1).add(prev[1]);
    }
}
