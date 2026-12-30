class Solution {
    private int sumOfDigits(int num) {
        int sum = 0;
        while (num!=0) {
            sum+=num%10;
            num = (int)(num/10);
        }
        return sum;
    }
    public int smallestIndex(int[] nums) {
        int sum;
        for (int i=0;i<nums.length;i++) {
            sum = sumOfDigits(nums[i]);
            if (sum == i) return i;
        }
        return -1;
    }
}