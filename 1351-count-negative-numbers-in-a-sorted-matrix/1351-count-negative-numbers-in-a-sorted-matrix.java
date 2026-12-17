class Solution {
    public int countNegatives(int[][] grid) {
        int cnt = 0;
        for(int[] arr:grid){
            for(int i:arr){
                if(i<0){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}