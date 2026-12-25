class Solution {
    public int findPeakElement(int[] nums) {int i,z=0, max=Integer.MIN_VALUE;
     for(i=0;i<nums.length;i++)
     {
   if(nums[i]>max)
   {
   max=nums[i];
   z=i;
   }
     }
    return z;
}
}