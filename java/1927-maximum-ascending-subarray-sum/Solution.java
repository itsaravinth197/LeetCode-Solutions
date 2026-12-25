class Solution {
    public int maxAscendingSum(int[] nums) {int max=nums[0],sum=nums[0];
     for(int j=1;j<nums.length;j++)
          {
            sum=(nums[j]>nums[j-1])?sum+nums[j]:nums[j];
            if(sum>max)max=sum;
          }
           return max;   
    }
}   