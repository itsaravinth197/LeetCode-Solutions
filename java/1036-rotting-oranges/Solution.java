class Pair{
    int row;
    int col;
    int tm;
    Pair(int row,int col,int tm)
    {
        this.row=row;
        this.col=col;
        this.tm=tm;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        Queue<Pair> q=new LinkedList<>();
        int[][] visit=new int[n][m];
        int cntFresh=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]==2)
                {
                    q.add(new Pair(i,j,0));
                    visit[i][j]=2;
                }
                else{
                    visit[i][j]=0;
                }
                if(grid[i][j]==1)cntFresh++;
            }
        }
        int tm=0;
        int[] drow={-1,1,0,0};
        int[] dcol={0,0,1,-1};
        int cnt=0;
        while(!q.isEmpty())
        {
            int r=q.peek().row;
            int c=q.peek().col;
            int t=q.peek().tm;
            tm=Math.max(tm,t);
            q.remove();
            for(int i=0;i<4;i++)
            {
                int nrow=r+drow[i];
                int ncol=c+dcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && visit[nrow][ncol]==0 && grid[nrow][ncol]==1)
                {
                    q.add(new Pair(nrow,ncol,t+1));
                    visit[nrow][ncol]=2;
                    cnt++;
                }
            }
        }
        if(cnt!=cntFresh)return -1;
        return tm;
    }
}