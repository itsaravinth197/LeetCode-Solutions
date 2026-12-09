class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;

        if(n == 0) return;

        k = k % n;

        int c = 0;
        int res[] = new int[n];

        for(int i = 0; i < k; i++) {
            res[i] = nums[n-k+i];
        }

        for(int j = k; j < n; j++) {
            res[j] = nums[c];
            c++;
        }

        for(int i = 0; i < n; i++) {
            nums[i] = res[i];
        }
    }
}