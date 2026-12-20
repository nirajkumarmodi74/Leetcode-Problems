class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double sum = 0;
        for(int i=0;i<k;i++){
            sum +=nums[i];
        }
        double max = sum/(k*1.0);
        n = n-k;
        for(int i=0;i<n;i++){
            sum+=nums[i+k];
            sum-=nums[i];
            double m = sum/(k*1.0);
            max = Math.max(max,m);
        }
        return max;
    }
}