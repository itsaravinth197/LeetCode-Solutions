class Solution {
    public int numOfSubarrays(int[] arr) {
        long odd = 0, even = 1;
        long prefix = 0;
        long mod = 1000000007;

        for (int num : arr) {
            prefix += num;

            if (prefix % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        return (int)((odd * even) % mod);
    }
}