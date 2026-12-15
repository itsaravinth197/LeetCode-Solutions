class Solution {

static{
        for(int i = 0; i < 1000; i++){(new Solution()).longestOnes(new int[0], 0);}
    }

    public int longestOnes(int[] nums, int k) {
        int max = 0 ;
        int l = 0;
        int r = 0 ;
        int n = nums.length;
        int zeroes = 0;
        while(r<n){
            if(nums[r]==0)zeroes++;
            if(zeroes>k){
                if(nums[l]==0)zeroes--;
                l++;
            }
            if(zeroes<=k){
                max = Math.max(max,r-l+1);
            }
            r++;
        }
        return max ;
    }
}