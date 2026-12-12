class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;
        for (int i : nums) {
            if (i > max1) {
                max2 = max1;
                max1 = i;
            } else if (i > max2) {
                max2 = i;
            }
            if (i < min1) {
                min2 = min1;
                min1 = i;
            } else if (i < min2) {
                min2 = i;
            }
        }
        // long mul1 = Math.abs(max1 * max2);
        // long mul2 = Math.abs(min1 * min2);
        // long mul3 = Math.abs(min2 * max1);
        // long mul4 = Math.abs(min1 * max2);
        // long mul = Math.max(mul1, Math.max(mul2, Math.max(mul3, mul4)));
        // long mul1 = Math.abs(max1 * max2);
        // long mul2 = Math.abs(min1 * min2);
        long mul = Math.max(
                Math.max(Math.abs(max1 * max2), Math.abs(min1 * min2)),
                Math.max(Math.abs(min1 * max1), Math.abs(min2 * max2)));
        return mul * 100000L;
        // return mul * 100000L;
    }
}