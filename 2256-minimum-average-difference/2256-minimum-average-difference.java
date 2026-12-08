class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long sum;
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        sum = prefix[n - 1];
        long ans = Long.MAX_VALUE;
        int minIndex = -1;
        for (int i = 0; i < n; i++) {
            long first = prefix[i] / (i + 1);
            long last = 0;
            if (i != n - 1) {
                last = (sum - prefix[i]) / (n - i - 1);
            }
            long diff = Math.abs(last - first);
            if (diff < ans && minIndex < i) {
                ans = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}