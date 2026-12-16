class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    public int atMost(int nums[],int k)
    {
        int left=0;
        int right=0;
        int ans=0;
        int sum=0;
        while(right<nums.length)
        {
            sum+=nums[right]%2;
            while(sum>k)
            {
                sum-=nums[left]%2;
                left++;
            }
            ans+=right-left+1;
            right++;
        }
        return ans;
    }
}