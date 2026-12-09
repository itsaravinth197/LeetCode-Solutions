class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        
        int maxLen = 1;
        int inc = 1;
        int dec = 1;
        
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] < nums[i+1]) {
                inc++;
                dec = 1; // reset decreasing streak
            } else if (nums[i] > nums[i+1]) {
                dec++;
                inc = 1; // reset increasing streak
            } else {
                inc = 1;
                dec = 1; // reset both if elements are equal
            }
            
            maxLen = Math.max(maxLen, Math.max(inc, dec));
        }
        
        return maxLen;
    }
}