class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        int majEl=0;
        for(int i=0;i<nums.length;i++)
        {
            if(count==0) majEl=nums[i];
            if(nums[i]==majEl)count++;
            else count--;
        }
        return majEl;
    }
}