class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] arr : operations){
            int idx = map.get(arr[0]);
            nums[idx] = arr[1];
            map.remove(arr[0]);
            map.put(arr[1],idx);
        }
        return nums;
    }
}