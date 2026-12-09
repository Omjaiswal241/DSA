class Solution {
    int timer=1;
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<connections.size();i++)
        {
            int u=connections.get(i).get(0);
            int v=connections.get(i).get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int dt[]=new int[n];
        int low[]=new int[n];
        List<List<Integer>> res=new ArrayList<>();
        dfs(0,-1,adj,new boolean[n],dt,low,res);
        return res;
    }
    public void dfs(int node,int pnode,List<List<Integer>> adj,boolean visited[],int dt[],int low[],List<List<Integer>> res)
    {
        visited[node]=true;
        dt[node]=low[node]=timer++;
        for(int nbr:adj.get(node))
        {
            if(pnode==nbr)
            {
                continue;
            }
            if(visited[nbr]==false)
            {
                dfs(nbr,node,adj,visited,dt,low,res);
                low[node]=Math.min(low[nbr],low[node]);
                if(low[nbr]>dt[node])
                {
                    List<Integer> temp=new ArrayList<>();
                    temp.add(node);
                    temp.add(nbr);
                    res.add(new ArrayList<>(temp));
                }
            }
            else
            {
                low[node]=Math.min(low[node],dt[nbr]);
            }
        }
    }
}