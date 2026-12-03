class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        int max = -1;
        for(int i : arr){
            max = Math.max(i,max);
            set.add(i);
        }
        int cnt = 0;
        for(int i=1;i<=max+k;i++){
            if(!set.contains(i)){
                cnt++;
                if(cnt==k){
                    return i;
                }
            }
        }
        return -1;
    }
}