class Solution {
    public int reverse(int n) {
        boolean isNegative = n < 0;
        String s = String.valueOf(Math.abs((long)n));
        String reversed = new StringBuilder(s).reverse().toString();

        long num = Long.parseLong(reversed);

        if (isNegative) {
            num = -num;
        }

        if (num < Integer.MIN_VALUE || num > Integer.MAX_VALUE) {
            return 0;
        }

        return (int) num;
    }
}