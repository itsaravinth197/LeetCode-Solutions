class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int ini=image[sr][sc];
        int [][] ans=image;
        if(ini == color)return image;
        int[] delrow={-1,+1,0,0};
        int[] delcol={0,0,-1,+1};
        dfs(sr,sc,ans,image,color,delrow,delcol,ini);
        return ans;
    }
    public void dfs(int r,int c,int[][] ans,int[][] image,int color,int delrow[],int[] delcol,int ini)
    {
        ans[r][c]=color;
        int n=image.length;
        int m=image[0].length;
        for(int i=0;i<4;i++)
        {
            int nrow=r+delrow[i];
            int ncol=c+delcol[i];
            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && image[nrow][ncol]==ini && ans[nrow][ncol]!=color)
            {
                dfs(nrow,ncol,ans,image,color,delrow,delcol,ini);
            }
        }
    }
}