class Solution {
    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                char x=board[i][j];
                if(x==word.charAt(0))
                {
                    boolean res=solve(board,i,j,0,word,new boolean[n][m]);
                    if(res)
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean solve(char board[][],int i,int j,int cnt,String word,boolean visited[][])
    {
        if(cnt==word.length())
        {
            return true;
        }
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || visited[i][j] || board[i][j]!=word.charAt(cnt))
        {
            return false;
        }
        visited[i][j]=true;
        boolean top=solve(board,i-1,j,cnt+1,word,visited);
        boolean left=solve(board,i,j-1,cnt+1,word,visited);
        boolean down=solve(board,i+1,j,cnt+1,word,visited);
        boolean right=solve(board,i,j+1,cnt+1,word,visited);
        visited[i][j]=false;
        return top || left || down || right;
    }
}