class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int[] visit=new int[n];
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(visit[i]==0)
            {
                count++;
                dfs(i,isConnected,visit);
            }
        }
        return count;
    }

    public void dfs(int node,int[][] isConnected,int[] visit)
    {
        visit[node]=1;
        for(int i=0;i<isConnected.length;i++)
        {
            if(isConnected[node][i]==1 && visit[i]==0)
            {
                dfs(i,isConnected,visit);
            }
        }
    }
}