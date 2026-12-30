class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        arr = [0]*n
        for u,v in edges:
            arr[v]=arr[v]|1<<u
        m = (1<<n)-1
        dp = [-1]*(1<<n)
        dp[0]=0
        for x in range(m):
            cur=dp[x]
            if cur==-1:
                continue
            y = x.bit_count()+1
            p = m^x
            while p:
                lsb = p&-p
                i = lsb.bit_length()-1
                if (x&arr[i])==arr[i]:
                    n = x|lsb
                    val = cur+score[i]*y
                    if val>dp[n]:
                        dp[n]=val
                p^=lsb
        return dp[m]