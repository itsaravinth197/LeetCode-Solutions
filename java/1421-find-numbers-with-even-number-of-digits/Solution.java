class Solution {
    public boolean iseven(int num)
    {
        int count=0;
        while(num>0)
        {
            count++;
            num/=10;
        }
        return count%2==0;
    }
    public int findNumbers(int[] nums) {
        int ans=0;
        for(int i:nums)
        {
            if(iseven(i)) ans++;
        }
        return ans;
    }
}